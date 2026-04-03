package edu.ecommerce;

public class Order {
    // Atribut class Order
    private String orderId;
    private String customerName;
    private double total;

    // Constructor untuk Order
    public Order(String orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.total = 0.0;
    }

    // ==========================================
    // INNER CLASS: OrderItem
    // ==========================================
    public class OrderItem {
        private String productName;
        private double price;
        private int quantity;

        // Constructor untuk OrderItem
        public OrderItem(String productName, double price, int quantity) {
            this.productName = productName;
            this.price = price;
            this.quantity = quantity;
        }

        // Method untuk menghitung subtotal per barang
        public double getSubtotal() {
            return this.price * this.quantity;
        }

        // Getter agar datanya bisa dibaca saat ditampilkan
        public String getProductName() { return productName; }
        public double getPrice() { return price; }
        public int getQuantity() { return quantity; }
    }
    // ==========================================

    // Method class Order: Menghitung total semua barang
    public double hitungTotal(OrderItem[] items) {
        double hitungSementara = 0;
        // Menggunakan perulangan untuk menjumlahkan subtotal
        for (OrderItem item : items) {
            hitungSementara += item.getSubtotal();
        }
        this.total = hitungSementara; // Simpan ke atribut total
        return this.total;
    }

    // Method class Order: Menampilkan rincian pesanan
    public void tampilkanRincian(OrderItem[] items) {
        System.out.println("=== Rincian Pesanan ===");
        System.out.println("Order ID      : " + this.orderId);
        System.out.println("Nama Customer : " + this.customerName);
        System.out.println("-----------------------------------");

        // Menampilkan masing-masing barang
        for (int i = 0; i < items.length; i++) {
            System.out.println((i + 1) + ". " + items[i].getProductName());
            System.out.println("   Harga    : Rp " + items[i].getPrice());
            System.out.println("   Quantity : " + items[i].getQuantity());
            System.out.println("   Subtotal : Rp " + items[i].getSubtotal());
        }
        System.out.println("-----------------------------------");

        // Memanggil method hitungTotal untuk menampilkan total akhir
        System.out.println("TOTAL BAYAR   : Rp " + hitungTotal(items));
        System.out.println("===================================");
    }
}