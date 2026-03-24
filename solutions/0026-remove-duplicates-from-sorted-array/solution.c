int removeDuplicates(int* arr, int numsSize) {
    int i=0;
    for(int j=0;j<numsSize;j++)
    {
        if(arr[i]!=arr[j])
        {
        i+=1;
        arr[i]=arr[j];
        }
    }
    return i+1;
}
