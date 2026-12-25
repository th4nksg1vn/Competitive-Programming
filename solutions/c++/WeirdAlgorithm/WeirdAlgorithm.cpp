#include <iostream>
#include <string>

using ll = long long;
using namespace std;

string weirdAlgorithm(ll start){
	string result = to_string(start) + " ";
	ll n = start;

	while(n != 1){
		if(n%2 == 0)
			n /= 2;
		else
			n = 3*n + 1;

		result += to_string(n) + " ";
	}

	return result.substr(0, result.size() - 1);

}

int main(){
	ll n;

	cin>>n;
	cout<<weirdAlgorithm(n);
}