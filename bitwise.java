public class bitwise {
    public static void main(String[] args) {
        int a = 12; // 1100 in binary
        int b = 5;  // 0101 in binary

        int andResult = a & b; // Bitwise AND
        int orResult = a | b;  // Bitwise OR
        int xorResult = a ^ b; // Bitwise XOR
        int notResult = ~a;    // Bitwise NOT
        int leftShiftResult = a << 2; // Left shift by 2
        int rightShiftResult = a >> 2; // Right shift by 2

        System.out.println("Bitwise AND: " + andResult);
        System.out.println("Bitwise OR: " + orResult);
        System.out.println("Bitwise XOR: " + xorResult);
        System.out.println("Bitwise NOT: " + notResult);
        System.out.println("Left Shift: " + leftShiftResult);
        System.out.println("Right Shift: " + rightShiftResult);
    }
}
