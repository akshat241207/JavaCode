class ArrayToString {
    public static void main(String[] args) {
        String[] str = new String[]{"This","is","the","best",
        "and","most","detailed","course","on","java","on","the",
        "internet"};

        StringBuilder sb = new StringBuilder();
        for(String abc : str){
            sb.append(abc).append(" ");
        }
        System.out.println(sb);
    }
}
