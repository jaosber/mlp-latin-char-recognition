import numpy as np;
import sys;
import jpysocket;
import socket;
import time;

def main ():

    """
    print ('\n--------------------------------------------\n');
    print ('Number of arguments:', len(sys.argv), 'arguments.');
    print ('Argument List:', str(sys.argv));
    print ('\n--------------------------------------------\n'); """

    #print ("2+2=4");

    host='localhost';          #Host Name
    port=12345;                #Port Number
    _socket=socket.socket();   #Create Socket
    _socket.bind((host,port)); #Bind Port And Host
    _socket.listen(5);         #Socket is Listening

    print("Socket Is Listening...."); 
    connection,address = _socket.accept(); #Accept the Connection
    print("Connected To ",address); 

    msgsend=jpysocket.jpyencode("Thank You For Connecting."); #Encript The Msg
    connection.send(msgsend);      #Send Msg

    msgrecv=connection.recv(1024); #Recieve msg
    #msgrecv = jpysocket.jpydecode(msgrecv); #Decript msg


    isExit = "exit"; 
    i = 0; 


    while (not (isExit == msgrecv) ):

        try:
            msgrecv=connection.recv(1024); #Recieve msg
            msgrecv = jpysocket.jpydecode(msgrecv); #Decript msg
            print("From Client:",msgrecv); 

            msgsend = "Easy "+str(i); 
            i+=1;
            if (i >= 2500000):
                i = 0;

            msgsend=jpysocket.jpyencode(msgsend); #Encript The Msg
            connection.send(msgsend);      #Send Msg

        except:
            print("Socket Is Listening....");
            connection,address = _socket.accept(); #Accept the Connection
            msgsend=jpysocket.jpyencode("Thank You For Connecting."); #Encript The Msg
            connection.send(msgsend);      #Send Msg


       
    
    msgsend=jpysocket.jpyencode("Connection Closed."); #Encript The Msg
    connection.send(msgsend);      #Send Msg

    _socket.close(); #Close connection
    print("Connection Closed."); 
  

    return;


if __name__ == "__main__":
    main();





"""
print ('Server will close in 30 seconds.');
    i = 1;
    while i <= 30:
        print (i);
        i += 1;
        time.sleep (1); 
"""



