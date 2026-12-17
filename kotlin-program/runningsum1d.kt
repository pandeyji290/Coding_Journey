   class Solution{ 
  fun running(nums:IntArray):IntArray{
  var sum=0
  for(i in nums.indices){
    sum=sum+nums[i]
    nums[i]=sum
  }
  return nums
}
   }
  

fun main(){
  print(running(intArrayOf(1,2,3,4)).toList())
}