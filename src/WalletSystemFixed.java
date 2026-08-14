public class WalletSystemFixed {
    public static void main(String[] args) throws Exception {
        System.out.println("---GIAO DICH DA DUOC NANG CAP---");

        long currentBlance = 2147000000L;
        long depositAmount = 1000000L;

        long newBlance = currentBlance + depositAmount;
        System.out.println("Só dư sau khi nap" + newBlance + "VND");

        System.out.println("---thong ke chi tieu da chan 0--");
        long totalSpent = 99L;
        long transactionCount = 3L;

        long averageSpent;

        if (transactionCount == 0) {
            averageSpent = 0L;
            System.out.println("Cảnh bao : Số lượng giao dịch bằng 0 gán chi tiêu trung binh =0");

        } else {
            averageSpent = totalSpent / transactionCount;
        }
        System.out.println("Chi tieu trung binh moi giao dich: " + averageSpent + " VND");
        System.out.println("ưng dụng chạy muọt m từ trên xug dưới");

    }
}
