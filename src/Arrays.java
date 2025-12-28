public interface Arrays {
    public static int[] creaArray(int longitud){
        int[] array = new int[longitud];
        return array;
    }

    public static int[] creaArrayAleatorio(int longitud, int max, int min){
        int[] array = creaArray(longitud);
        for(int i = 0; i < longitud; i++){
            array[i] = (int)(Math.random()*(max - min +1)) + min;
        }
        return array;
    }

    @SuppressWarnings("ManualArrayToCollection")
} 
