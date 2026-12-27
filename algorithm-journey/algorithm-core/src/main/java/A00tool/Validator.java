package A00tool;

/*
*学习算法的语言问题以及如何开通gpt4
一定要熟练掌握一门编程语言，任何语言都可以
直接解决算法问题，gpt4失误比较多，但是对于已经有的实现，生成不同语言的版本效果不错
一份java代码可以用gpt-4来转化的实例，展现一下如何沟通的，还是挺不错的
一定要对gpt4的回答，有鉴别的能力，不然会出大问题的！
* 学习算法的语言问题以及如何开通gpt4
第一步：“科学上网”、“梯子”
不能多说！也不做教学！只是给出一些关键提醒
1）不要使用第1代vpn，要使用第2代“机场服务”（shadowsocks/shadowsocksR/V2Ray协议）
2）怎么区分？1代vpn没有订阅码的概念；第2代“机场服务”会有订阅码
3）购买到订阅码之后（自己找！），填入到第三方客户端，拉取节点即可
   1，PC、安卓用户，推荐使用clash
   2，Mac、IOS用户，推荐使用surge
4）买到的订阅码代表服务提供商（众多！自己找！），客户端是工具，任何订阅码都利用客户端进行连接
5）要确保是“机场服务”！（shadowsocks/shadowsocksR/V2Ray）
自行搜索关键红字名词！不能多说了！
第二步：普通gpt账号并升级到gpt4
坑：不要使用虚拟信用卡的方式，容易被骗！而且自己折腾很费时费力且容易被封！
安卓用户推荐 直接某宝购买整套gpt升级服务，省心、稍贵
IOS用户可以根据如下步骤自己折腾一下，可以完全拥有一整套账号（有用！），比某宝购买稍微便宜一些

如何获得普通gpt账号？
1，具备“梯子”
2，注册谷歌邮箱，可以用大陆地区手机号
3，去往 https://openai.com/，用谷歌邮箱开通普通gpt账号
4，开通期间需要国外手机号！可以用 https://sms-activate.org/cn 租用虚拟国外手机号
5，只需要验证码，随后不再用到！所以在上面链接里租用虚拟电话20分钟即可（可接收验证码，花费很少）
6，普通gpt账号开通成功
如何将普通gpt账号升级到gpt4账号？
如下几点只针对IOS用户，chatgpt针对IOS用户有专属升级通道
1，谷歌搜索：ios美区账号购买。花费7~10元
2，购买 apple美区礼品卡，给美区的ios账号充值
3，用iPhone登录美区账号，在 美区商店 下载chatgpt app
4，用刚刚获得的 gpt普通账号，登录手机端的 chatgpt app
5，用 ios美区账号订阅chatgpt app的升级服务，从ios美区账号扣费
6，网页端同步升级到了gpt4，以后只要通过 apple美区礼品卡，给ios美区账号充值即可
*
*
*
* */

/*
* 对数器的实现
1，你想要测的方法a（最优解）
2，实现复杂度不好但是容易实现的方法b（暴力解）
3，实现一个随机样本产生器（长度也随机、值也随机）
4，把方法a和方法b跑相同的输入样本，看看得到的结果是否一样
5，如果有一个随机样本使得比对结果不一致，打印这个出错的样本进行人工干预，改对方法a和方法b
6，当样本数量很多时比对测试依然正确，可以确定方法a（最优解）已经正确。

关键是第5步，找到一个数据量小的错误样本，便于你去带入debug
然后把错误例子带入代码一步一步排查
Print大法、断点技术都可以
对数器的门槛其实是比较高的，因为往往需要在两种不同思路下实现功能相同的两个方法，暴力一个、想象中的最优解是另一个。
以后的很多题目都会用到对数器，几乎可以验证任何方法，尤其在验证贪心、观察规律方面很有用
到时候会丰富很多对数器的实战用法，这里只是一个简单易懂的示例

*
* */
public class Validator {

	// 为了验证
	public static void main(String[] args) {
		// 随机数组最大长度
		int N = 200;
		// 随机数组每个值，在1~V之间等概率随机
		int V = 1000;
		// testTimes : 测试次数
		int testTimes = 50000;
		System.out.println("测试开始");
		for (int i = 0; i < testTimes; i++) {
			// 随机得到一个长度，长度在[0~N-1]
			int n = (int) (Math.random() * N);
			// 得到随机数组
			int[] arr = randomArray(n, V);
			int[] arr1 = copyArray(arr);
			int[] arr2 = copyArray(arr);
			int[] arr3 = copyArray(arr);
			selectionSort(arr1);
			bubbleSort(arr2);
			insertionSort(arr3);
			if (!sameArray(arr1, arr2) || !sameArray(arr1, arr3)) {
				System.out.println("出错了!");
				// 当有错了
				// 打印是什么例子，出错的
				// 打印三个功能，各自排序成了什么样
				// 可能要把例子带入，每个方法，去debug！
			}
		}
		System.out.println("测试结束");
	}

	// 为了验证
	// 得到一个随机数组，长度是n
	// 数组中每个数，都在1~v之间，随机得到
	public static int[] randomArray(int n, int v) {
		int[] arr = new int[n];
		for (int i = 0; i < n; i++) {
			// Math.random() -> double -> [0,1)范围山的一个小数，0.37463473126、0.001231231，等概率！
			// Math.random() * v -> double -> [0,v)一个小数，依然等概率
			// (int)(Math.random() * v) -> int -> 0 1 2 3 ... v-1，等概率的！
			// (int) (Math.random() * v) + 1 -> int -> 1 2 3 .... v，等概率的！
			arr[i] = (int) (Math.random() * v) + 1;
		}
		return arr;
	}

	// 为了验证
	public static int[] copyArray(int[] arr) {
		int n = arr.length;
		int[] ans = new int[n];
		for (int i = 0; i < n; i++) {
			ans[i] = arr[i];
		}
		return ans;
	}

	// 为了验证
	public static boolean sameArray(int[] arr1, int[] arr2) {
		int n = arr1.length;
		for (int i = 0; i < n; i++) {
			if (arr1[i] != arr2[i]) {
				return false;
			}
		}
		return true;
	}

	// 数组中交换i和j位置的数
	public static void swap(int[] arr, int i, int j) {
		int tmp = arr[i];
		arr[i] = arr[j];
		arr[j] = tmp;
	}

	// 选择排序
	public static void selectionSort(int[] arr) {
		if (arr == null || arr.length < 2) {
			return;
		}
		for (int minIndex, i = 0; i < arr.length - 1; i++) {
			minIndex = i;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] < arr[minIndex]) {
					minIndex = j;
				}
			}
			swap(arr, i, minIndex);
		}
	}

	// 冒泡排序
	public static void bubbleSort(int[] arr) {
		if (arr == null || arr.length < 2) {
			return;
		}
		for (int end = arr.length - 1; end > 0; end--) {
			for (int i = 0; i < end; i++) {
				if (arr[i] > arr[i + 1]) {
					swap(arr, i, i + 1);
				}
			}
		}
	}

	// 插入排序
	public static void insertionSort(int[] arr) {
		if (arr == null || arr.length < 2) {
			return;
		}
		for (int i = 1; i < arr.length; i++) {
			for (int j = i - 1; j >= 0 && arr[j] > arr[j + 1]; j--) {
				swap(arr, j, j + 1);
			}
		}
	}

}