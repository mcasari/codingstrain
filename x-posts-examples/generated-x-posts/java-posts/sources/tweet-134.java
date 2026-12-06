// ❌ Closed? No — every new discount edits this class
class Pricer {
    double price(String type, double amount) {
        if (type.equals("VIP")) return amount * 0.9;
        if (type.equals("STAFF")) return amount * 0.8;
        return amount; // next promo? edit again
    }
}

// ✅ Open for extension — new Discount, no Pricer change
interface Discount { double apply(double amount); }
record VipDiscount() implements Discount {
    public double apply(double a) { return a * 0.9; }
}
class Pricer {
    double price(Discount d, double amount) {
        return d.apply(amount);
    }
}
