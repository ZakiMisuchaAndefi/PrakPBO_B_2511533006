package shop.demo;

import shop.model.Voucher;

/** Contoh voucher yang diterima dan ditolak oleh Voucher.Builder. */
public class VoucherDemo {

    public static void main(String[] args) {
        Voucher valid = new Voucher.Builder("HEMAT10", 10)
                .minimumPurchase(100_000)
                .description("Diskon belanja")
                .build();
        System.out.println("Voucher sah: " + valid.getCode() + " ("
                + valid.getPercent() + "%, minimum Rp" + valid.getMinimumPurchase() + ")");

        try {
            new Voucher.Builder("DISKON60", 60).build();
            System.out.println("Voucher tidak sah: DITERIMA (seharusnya ditolak!)");
        } catch (IllegalStateException e) {
            System.out.println("Voucher tidak sah: ditolak -> " + e.getMessage());
        }
    }
}
