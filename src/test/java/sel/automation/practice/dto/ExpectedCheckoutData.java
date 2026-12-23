package sel.automation.practice.dto;

public record ExpectedCheckoutData(
        String shippingAddress,
        String shippingPrice,
        String shippingMethodName,
        String shippingCarrier
) { }
