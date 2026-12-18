public class Sting1 {
    public static void main(String args[]) {
        StringBuilder sb = new StringBuilder("Tony");
        System.out.println(sb);
        // char at
        System.out.println(sb.charAt(0));
        // set chat atṇ
        sb.setCharAt(0, 'P');
        System.out.println(sb);
        // insert at
        sb.insert(0, "T");
        System.out.println(sb);
        // delete at
        sb.delete(0, sb.length());
        System.out.println(sb);
        // append
        sb.append('T');
        System.out.println(sb);
        sb.append('O');
        System.out.println(sb);
        sb.append('N');
        System.out.println(sb);
        sb.append('Y');
        System.out.println(sb);
    }
}
