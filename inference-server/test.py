import numpy as np;



def getArray (strarr :str) -> np.ndarray : 
    
    aux = ""; 
    
    #print ( strarr.count (",") );
    arr = np.ndarray ( shape = (1, strarr.count (",")+1 ) , dtype = 'float32' , buffer = None ); 
    next = 0; 

    for i in strarr:
        
        #print ('char:',i); 
        
        if (i == ','):
            
            if (next <  arr.shape[1] ):
                arr[0][next] = float (aux); 

            next += 1; 
            aux = ""; 

        else: aux += i; 

    arr[0][next] = float (aux); 
    
    return arr; 

def getArrayList (strList : list) -> np.ndarray:

    arr = np.ndarray ( shape = (1, len (strList) ) , dtype = 'float32' , buffer = None ); 
    next = 0; 

    i = ""; 
    for i in strList:
        arr[0][next] = float (i); 
        print (i); 
        next += 1; 



    return arr; 

def printArray (arr : np.ndarray):

    print (arr);

    return; 


def main ():

    List = ["1","2","3"]; 

    #print (getArray("1,2,3,4,5.812,3.141592")); 

    print ( getArrayList (List) ); 

    return; 



if __name__ == "__main__":
    main(); 
