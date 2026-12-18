class Solution{
    fun permutationarray(nums:IntArray):IntArray{
        var ans=IntArray(nums.size)
        for(i in ans.indices){
            ans[i]=nums[nums[i]]
        }
        return ans
    }
}

fun main(){
    val obj=Solution()
    val nums=IntArrayOf(0,1,2,3,4,5)
    println(obj.Solution(nums).toList())
}
