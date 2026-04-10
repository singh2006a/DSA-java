public static void main(String[] args)
class MergeSortTempArrayList{
    static void mergeSort(int[] arr,int l,int r)
    int[] arr={5,4,6,3};
    MergeSort(arr,l)
class MergeSort(int[] arr,int l,int r){
    if(l>=r) return;
    int mid=(l+r)/2;
    mergeSort(arr,l,mid);
    mergeSort(arr,mid+1,r);
    merge(arr,l,mid,r);
}
ArrayList<Integer>temp=new ArrayList<>();
int i=l;
int l=mid+1;
while(i<=mid && j<=r){
    if(arr[i]<=arr[j]){
        temp.add(arr[i]);
        i++;
    }else{
        temp.add(arr[j]);
        j++;
    }
}while
}