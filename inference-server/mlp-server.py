
import sys;
import jpysocket;
import socket as s;
import numpy as np;
#import matplotlib.pyplot as plt;
from tensorflow import keras;
import time;
import codecs; 


def getArray (strarr :str) -> np.ndarray : 
    
    aux = ""; 
    
    #print ( strarr.count (",") );
    arr = np.ndarray ( shape = (1, strarr.count (",") ) , dtype = 'float32' , buffer = None ); 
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
        next += 1; 

    return arr; 


def printArray (arr : np.ndarray):

    print (arr); 

    return; 


def main ():


    #print ("2+2=4");

    # Recrea exactamente el mismo modelo, incluyendo sus pesos y el optimizador
    #model = keras.models.load_model('MLP_NumericDigits.h5'); #MLP_Caracteres.h5

    model = keras.models.load_model('MLP_Caracteres.h5'); 

    # Show the model architecture
    model.summary(); 


    host='localhost';          #Host Name
    port=12345;                #Port Number
    _socket=s.socket();   #Create Socket
    _socket.bind((host,port)); #Bind Port And Host
    _socket.listen(5);         #Socket is Listening


    print ("\n**************************************************************\n"); 

    print("Socket a la espera conexion con cliente..."); 
    connection,address = _socket.accept(); #Accept the Connection
    print("Conexion establecida con: ",address); 

    print ("\n**************************************************************\n"); 

    #msgsend=jpysocket.jpyencode("Gracias por conectarte a la red neuronal."); #Encript The Msg
    #connection.send(msgsend);      #Send Msg

    
    completeMsg = ""; 
    msgrecv = ""; 
    isExit = "exit"; 
    msgsend = ""; 
    i = 0; 

    print ("\n****************************************************************************************\n "); 

    while (not (isExit ==  msgrecv) ):

        try:
            
            ListData = []; 

            while (not ("done" == msgrecv) ):
                
                msgrecv=connection.recv(1024); #Recieve msg
                msgrecv = jpysocket.jpydecode(msgrecv); #Decript msg
                
                #print(i,":",msgrecv); i+= 1; 
                if ("done" != msgrecv):
                    #completeMsg += msgrecv+",";
                    ListData.append (msgrecv); 
                    msgsend=jpysocket.jpyencode("Done"); #Encript The Msg
                    connection.send(msgsend);      #Send Msg

                if ("exit" == msgrecv):
                    msgsend=jpysocket.jpyencode("Done"); 
                    connection.send(msgsend); 
                    break; 
            
            if ( "exit" != msgrecv ):

                arrData = getArrayList (ListData); 
                prediction = model.predict( arrData ); 
                msgsend = str ( np.argmax (prediction[0]) ); 
                
                print ("Prediccion: ",msgsend); 
                
                msgsend=jpysocket.jpyencode(msgsend); #Encript The Msg
                connection.send(msgsend);      #Send Msg


        except:
            print("Socket a la espera de cliente..."); 
            connection,address = _socket.accept(); #Accept the Connection
            msgrecv = ""; 

    
    print ("\n****************************************************************************************\n "); 
    _socket.close(); #Close connection
    print("Conexion cerrada.\n\n"); 

    #print (arrData); 
    #print (arrData.shape); 
    


    return; 


if __name__ == "__main__":
    main();



"""


 msgrecv=connection.recv(32768); #Recieve msg
            msgrecv = jpysocket.jpydecode(msgrecv); #Decript msg
            print("Cliente:",msgrecv); 
            
            arr = getArray (msgrecv); 
            prediction = model.predict(  arr ); 

            msgsend = ""+ str ( np.argmax (prediction[0]) ); 
            print ("Prediccion:",msgrecv); 
            
            msgsend=jpysocket.jpyencode(msgsend); #Encript The Msg
            connection.send(msgsend);      #Send Msg

"""





"""  
    ListData = []; 
    while (not ("done" == msgrecv) ):
        
        msgrecv=connection.recv(1024); #Recieve msg
        msgrecv = jpysocket.jpydecode(msgrecv); #Decript msg
        

 
        #print(i,":",msgrecv); i+= 1; 
        if ("done" != msgrecv):
            #completeMsg += msgrecv+",";
            ListData.append (msgrecv); 
            msgsend=jpysocket.jpyencode("Done"); #Encript The Msg
            connection.send(msgsend);      #Send Msg


    arrData = getArrayList (ListData); 
    prediction = model.predict(  arrData ); 
    msgsend = str ( np.argmax (prediction[0]) ); 
    
    print ("Prediccion: ",msgsend); 
    print ("Mensaje servidor:",msgsend); 
    
    msgsend=jpysocket.jpyencode(msgsend); #Encript The Msg
    connection.send(msgsend);      #Send Msg

"""