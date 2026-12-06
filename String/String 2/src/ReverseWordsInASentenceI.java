public class ReverseWordsInASentenceI {
    public String reverseWords(String input) {
        if(input==null){
            return input;
        }
        char[] array = input.toCharArray();
        reverse(array,0,array.length-1);
        int start=0;
        for(int i=0;i<array.length;i++){
            if(array[i]==' '){
                reverse(array,start,i-1);
                start=i+1;
            }
        }
        reverse(array,start,array.length-1);
        return new String(array);



        // Write your solution here
    }
    private void reverse(char[] array,int left,int right){

        while(left<right){
            char tmp=array[left];
            array[left]=array[right];
            array[right]=tmp;
            left++;
            right--;
        }
    }
}
