#include <iostream>
#include <vector>

using namespace std;

vector<int> bubbleSort(vector<int> vec){
    int n = vec.size();

    for (int i = 0; i < n-1; i++)
    {
        bool swapped = false;
        for (int j = 0; j < n-i-1; j++)
        {
            if (vec[j] > vec[j+1])
            {
                int temp = vec[j];
                vec[j] = vec[j+1];
                vec[j+1] = temp;

                swapped = true;
            }
            
        }
        if(!swapped) break;
        
    }

    return vec;
    
}

int main(){
    int n;
    cout << "Enter total number of elements you want in the array: ";
    cin >> n;
    vector<int> vec(n);

    cout << "Enter the elements separated by space: ";
    for (int i = 0; i < n; i++)
    {
        cin >> vec[i];
    }

    vec = bubbleSort(vec);

    for(int num: vec){
        cout << num << " ";
    }
    
    return 0;
}

