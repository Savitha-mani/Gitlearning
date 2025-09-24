package codingpractise;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class removeduplicateandsort {
	
	public Set<Integer> removeduplicate(int[] a) {
		Set<Integer> set=new HashSet<>();
		for(int ele :a) {
			set.add(ele);
		}
		return set;
	}
	
	public String sortarray(int[] a) {
		Set<Integer> uniqueElements=removeduplicate(a);
		Integer[] sortedArray = uniqueElements.toArray(new Integer[0]);
		Arrays.sort(sortedArray);
		return Arrays.toString(sortedArray);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a={30,20,50,60,40,20,10};
		removeduplicateandsort re=new removeduplicateandsort();
		System.out.println(re.sortarray(a));
	}

}
