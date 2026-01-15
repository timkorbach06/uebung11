package h3;
import java.util.Arrays;
public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] liste= {8,2,5,9,1,2,6,7};
		System.out.println(Arrays.toString(mergeSort(liste)));
	}
	public static int[] mergeSort(int[] liste) {
		if(liste.length<=1) return liste;
		int mid = liste.length / 2;
		int[] linkeListe=new int[mid];
		for(int i=0;i<mid;i++) {
			linkeListe[i]=liste[i];
		}
		int[] rechteListe=new int[liste.length-mid];
		for(int i=0;i<rechteListe.length;i++) {
			rechteListe[i]=liste[mid + i];
		}
		rechteListe=mergeSort(rechteListe);
		linkeListe=mergeSort(linkeListe);
		return merge(rechteListe,linkeListe);
	}
	public static int[] merge(int[] linkeListe,int[] rechteListe){
		int[] sortListe=new int[linkeListe.length+rechteListe.length];
		int i=0,j=0,k=0;
		while(i<linkeListe.length&&j<rechteListe.length) {
			if(linkeListe[i]<=rechteListe[j]) {
				sortListe[k]=linkeListe[i];
				i++;
			}else {
				sortListe[k]=rechteListe[j];
				j++;
			}
			k++;
		}
		if(i<linkeListe.length) {
			System.arraycopy(linkeListe, i, sortListe, k, linkeListe.length-i);
		}
		if(j<rechteListe.length) {
			System.arraycopy(rechteListe, j, sortListe, k, rechteListe.length-j);
		}
		return sortListe;
	}
}
