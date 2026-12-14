package com.sarees.inventoryservice.sales;

import com.sarees.inventoryservice.Service.StockItemService;
import com.sarees.inventoryservice.exception.ResourceNotFoundException;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.math.RoundingMode;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
@RequiredArgsConstructor
public class SaleService {

    private final SaleRepository saleRepository;
    private final StockItemService stockItemService;
    private final CatalogClient catalogClient;
    @Value("${gst.rate}")
    private BigDecimal gstRate;



    @Transactional   // all steps succeed, or none of them do
    public Sale createSale(SaleRequest request) {
        Sale sale = new Sale();
        sale.setCustomerName(request.customerName());
        sale.setCustomerPhone(request.customerPhone());
        sale.setSaleType(request.saleType());
        sale.setAmountPaid(request.amountPaid());

        BigDecimal total = BigDecimal.ZERO;

        for (SaleRequest.Item line : request.items()) {
            DesignPrice design = fetchDesign(line.designId());
            if (!design.active()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Design is inactive");
            }

            BigDecimal price = request.saleType() == SaleType.RETAIL
                    ? design.retailPrice()
                    : design.wholesalePrice();

            stockItemService.reduceStock(line.designId(), line.quantity());

            SaleItem item = new SaleItem();
            item.setDesignId(line.designId());
            item.setQuantity(line.quantity());
            item.setPricePerPiece(price);
            sale.getItems().add(item);

            total = total.add(price.multiply(BigDecimal.valueOf(line.quantity())));
        }

        if (request.amountPaid().compareTo(total) > 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Paid more than the total");
        }

        sale.setTotalAmount(total);
        BigDecimal taxable = total.multiply(BigDecimal.valueOf(100))
                .divide(BigDecimal.valueOf(100).add(gstRate), 2, RoundingMode.HALF_UP);
        sale.setGstRate(gstRate);
        sale.setTaxableAmount(taxable);
        sale.setGstAmount(total.subtract(taxable));
        return saleRepository.save(sale);
    }

    private DesignPrice fetchDesign(Long designId) {
        try {
            return catalogClient.getDesign(designId);
        } catch (FeignException.NotFound e) {
            throw new ResourceNotFoundException("Design not found with id: " + designId);
        } catch (FeignException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "Catalog Service is unavailable");
        }
    }

}