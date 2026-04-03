package edu.ecommerce;

public class MainApp {
    public static void main(String[] args) {

        // 1. Membuat objek dari Outer Class (Order)
        Order pesananSaya = new Order("ORD-9981", "Budi Santoso");

        // 2. Membuat 3 objek dari Inner Class (OrderItem)
        // PERHATIKAN CARANYA: objekOuter.new NamaInnerClass()
        Order.OrderItem barang1 = pesananSaya.new OrderItem("Laptop Asus", 12000000, 1);
        Order.OrderItem barang2 = pesananSaya.new OrderItem("Mouse Wireless", 250000, 2);
        Order.OrderItem barang3 = pesananSaya.new OrderItem("Flashdisk 64GB", 100000, 3);

        // Memasukkan barang-barang tersebut ke dalam Array
        Order.OrderItem[] keranjangBelanja = {barang1, barang2, barang3};

        // 3. Hitung total dan tampilkan rincian
        // Method ini dipanggil dari objek pesananSaya, dan kita kirimkan array keranjangBelanja ke dalamnya
        pesananSaya.tampilkanRincian(keranjangBelanja);
    }
}