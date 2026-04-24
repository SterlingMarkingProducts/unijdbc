/*      */ package asjava.unirpc;
/*      */ 
/*      */ import asjava.uniobjects.UniJava;
/*      */ import asjava.uniobjects.UniSSLDescriptor;
/*      */ import java.io.DataInputStream;
/*      */ import java.io.DataOutputStream;
/*      */ import java.io.IOException;
/*      */ import java.net.InetAddress;
/*      */ import java.net.SocketException;
/*      */ import java.net.UnknownHostException;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class UniRPCConnection
/*      */   extends UniRPC
/*      */ {
/*      */   private static final int UNIRPC_DEFAULT_TIMEOUT = 300;
/*      */   private boolean versionPromotion;
/*      */   private String currentHost;
/*      */   private String currentProxyHost;
/*      */   private String currentProxyToken;
/*      */   private InetAddress currentHostAddress;
/*      */   private InetAddress currentProxyAddress;
/*      */   private int currentPort;
/*      */   private int currentProxyPort;
/*      */   private int currentTransportType;
/*      */   private char[] currentService;
/*      */   private int currentTimeoutSeconds;
/*      */   private int currentCompressionThreshold;
/*      */   private byte currentEncryptionType;
/*      */   private byte lastEncryptionType;
/*      */   private int currentProxyConnectionID;
/*      */   private boolean isActive;
/*      */   private boolean isConnected;
/*      */   private boolean isProxyConnection;
/*      */   private boolean isMultiplexed;
/*      */   private boolean isClient;
/*      */   private boolean isEncryptionEnabled;
/*      */   private boolean isRPCError;
/*      */   private UniRPCSocket socket;
/*      */   private DataInputStream dataIn;
/*      */   private DataOutputStream dataOut;
/*      */   private int sslMode;
/*      */   private String serverId;
/*      */   
/*      */   public UniRPCConnection() {
/* 1923 */     this.versionPromotion = true;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1929 */     this.currentPort = -1;
/* 1930 */     this.currentProxyPort = -1;
/*      */ 
/*      */     
/* 1933 */     this.currentTimeoutSeconds = 0;
/* 1934 */     this.currentCompressionThreshold = 0;
/*      */ 
/*      */ 
/*      */     
/* 1938 */     this.isActive = false;
/* 1939 */     this.isConnected = false;
/* 1940 */     this.isProxyConnection = false;
/* 1941 */     this.isMultiplexed = false;
/* 1942 */     this.isClient = true;
/* 1943 */     this.isEncryptionEnabled = false;
/* 1944 */     this.isRPCError = false;
/*      */ 
/*      */ 
/*      */     
/* 1948 */     this.sslMode = 0;
/* 1949 */     this.serverId = ""; this.logger.finer("Enter", new Object[] { "<init>" }); UniJava.uniLog("Enter UniRPCConnection::UniRPCConnection()"); this.isActive = false; this.isConnected = false; this.isProxyConnection = false; this.isMultiplexed = false; this.currentTimeoutSeconds = 300; this.currentPort = 31438; this.currentTransportType = 1; this.currentEncryptionType = 0; this.currentProxyToken = ""; this.currentProxyConnectionID = 0; this.logger.finer("Exit", new Object[] { "<init>" }); UniJava.uniLog("Exit UniRPCConnection::UniRPCConnection()"); } public UniRPCConnection(int paramInt) { this.versionPromotion = true; this.currentPort = -1; this.currentProxyPort = -1; this.currentTimeoutSeconds = 0; this.currentCompressionThreshold = 0; this.isActive = false; this.isConnected = false; this.isProxyConnection = false; this.isMultiplexed = false; this.isClient = true; this.isEncryptionEnabled = false; this.isRPCError = false; this.sslMode = 0; this.serverId = ""; this.logger.finer("Enter: sslmode = {0}", new Object[] { Integer.valueOf(paramInt), "<init>" }); UniJava.uniLog("Enter UniRPCConnection::UniRPCConnection(int sslmode)"); this.sslMode = paramInt; this.isActive = false; this.isConnected = false; this.isProxyConnection = false; this.isMultiplexed = false; this.currentTimeoutSeconds = 300; this.currentPort = 31438; this.currentTransportType = 1; this.currentEncryptionType = 0; this.currentProxyToken = ""; this.currentProxyConnectionID = 0; if (this.sslMode == 2) { this.currentProxyPort = 31452; } else { this.currentProxyPort = 31448; }  this.logger.finer("Exit", new Object[] { "<init>" }); UniJava.uniLog("Exit UniRPCConnection::UniRPCConnection(int sslmode)"); } public UniRPCConnection(UniRPCConnection paramUniRPCConnection) throws UniRPCConnectionException { this.versionPromotion = true; this.currentPort = -1; this.currentProxyPort = -1; this.currentTimeoutSeconds = 0; this.currentCompressionThreshold = 0; this.isActive = false; this.isConnected = false; this.isProxyConnection = false; this.isMultiplexed = false; this.isClient = true; this.isEncryptionEnabled = false; this.isRPCError = false; this.sslMode = 0; this.serverId = "";
/*      */     this.logger.finer("Enter: host= {0}, port = {1}", new Object[] { paramUniRPCConnection.currentHost, Integer.valueOf(paramUniRPCConnection.currentPort), "<init>" });
/*      */     UniJava.uniLog("Enter UniRPCConnection::UniRPCConnection( UniRPCConnection aConnection )");
/*      */     if (paramUniRPCConnection == null || !paramUniRPCConnection.isConnected()) {
/*      */       UniRPCConnectionException uniRPCConnectionException = new UniRPCConnectionException(81002);
/*      */       String str = "UniRPCConnection::UniRPCConnection( UniRPCConnection aConnection ) " + uniRPCConnectionException.getMessage();
/*      */       UniJava.uniLog(str);
/*      */       throw uniRPCConnectionException;
/*      */     } 
/*      */     if (!paramUniRPCConnection.isProxyConnection()) {
/*      */       UniRPCConnectionException uniRPCConnectionException = new UniRPCConnectionException(81024);
/*      */       String str = "UniRPCConnection::UniRPCConnection( UniRPCConnection aConnection ) " + uniRPCConnectionException.getMessage();
/*      */       UniJava.uniLog(str);
/*      */       throw uniRPCConnectionException;
/*      */     } 
/*      */     if (paramUniRPCConnection.getSSLMode() == 1 || paramUniRPCConnection.getSSLMode() == 3) {
/*      */       UniRPCConnectionException uniRPCConnectionException = new UniRPCConnectionException(81024);
/*      */       String str = "UniRPCConnection::UniRPCConnection( UniRPCConnection aConnection ) " + uniRPCConnectionException.getMessage();
/*      */       UniJava.uniLog(str);
/*      */       throw uniRPCConnectionException;
/*      */     } 
/*      */     this.isActive = false;
/*      */     this.isConnected = false;
/*      */     this.isProxyConnection = true;
/*      */     this.isMultiplexed = true;
/*      */     paramUniRPCConnection.isMultiplexed = true;
/*      */     this.currentCompressionThreshold = paramUniRPCConnection.currentCompressionThreshold;
/*      */     this.currentHost = paramUniRPCConnection.currentHost;
/*      */     this.currentHostAddress = paramUniRPCConnection.currentHostAddress;
/*      */     this.currentPort = 31438;
/*      */     this.currentProxyHost = paramUniRPCConnection.currentProxyHost;
/*      */     this.currentProxyAddress = paramUniRPCConnection.currentProxyAddress;
/*      */     this.currentProxyPort = paramUniRPCConnection.currentProxyPort;
/*      */     this.currentProxyToken = paramUniRPCConnection.currentProxyToken;
/*      */     this.currentService = paramUniRPCConnection.currentService;
/*      */     this.currentTimeoutSeconds = paramUniRPCConnection.currentTimeoutSeconds;
/*      */     this.currentTransportType = paramUniRPCConnection.currentTransportType;
/*      */     this.currentEncryptionType = paramUniRPCConnection.currentEncryptionType;
/*      */     this.currentProxyConnectionID = 0;
/*      */     this.socket = paramUniRPCConnection.socket.multiplex();
/*      */     this.dataIn = paramUniRPCConnection.dataIn;
/*      */     this.dataOut = paramUniRPCConnection.dataOut;
/*      */     this.debugLevel = paramUniRPCConnection.debugLevel;
/*      */     this.debugWriter = paramUniRPCConnection.debugWriter;
/*      */     UniJava.uniLog("Exit UniRPCConnection::UniRPCConnection( UniRPCConnection aConnection )");
/*      */     this.logger.finer("Exit", new Object[] { "<init>" }); }
/*      */ 
/*      */   
/*      */   public void acceptConnect(UniRPCSocket paramUniRPCSocket) throws UniRPCConnectionException {
/*      */     this.logger.finer("Enter: aSocket.port = {0}", new Object[] { Integer.valueOf(paramUniRPCSocket.getPort()), "acceptConnect" });
/*      */     try {
/*      */       UniJava.uniLog("Enter UniRPCConnection::acceptConnect()");
/*      */       this.socket = paramUniRPCSocket;
/*      */       this.socket.setSoTimeout(this.currentTimeoutSeconds * 1000);
/*      */       this.socket.setSoLinger(true, this.currentTimeoutSeconds);
/*      */       this.socket.setTcpNoDelay(true);
/*      */       this.dataOut = new DataOutputStream(this.socket.getOutputStream());
/*      */       this.dataIn = new DataInputStream(this.socket.getInputStream());
/*      */       this.currentPort = paramUniRPCSocket.getPort();
/*      */       this.currentTransportType = 1;
/*      */     } catch (SocketException socketException) {
/*      */       String str = "Error : " + socketException.getMessage();
/*      */       UniJava.uniLog("UniRPCConnection::acceptConnect() " + str);
/*      */       throw new UniRPCConnectionException(81002);
/*      */     } catch (IOException iOException) {
/*      */       String str = "Error : " + iOException.getMessage();
/*      */       UniJava.uniLog("UniRPCConnection::acceptConnect() " + str);
/*      */       throw new UniRPCConnectionException(81002);
/*      */     } 
/*      */     this.isActive = true;
/*      */     this.isConnected = true;
/*      */     this.isProxyConnection = false;
/*      */     this.isMultiplexed = false;
/*      */     this.isClient = false;
/*      */     this.lastEncryptionType = 0;
/*      */     this.logger.finer("Exit", new Object[] { "acceptConnect" });
/*      */     UniJava.uniLog("Exit UniRPCConnection::acceptConnect()");
/*      */   }
/*      */   
/*      */   public void call(UniRPCPacket paramUniRPCPacket1, UniRPCPacket paramUniRPCPacket2) throws UniRPCConnectionException {
/*      */     this.logger.finer("Enter", new Object[] { "call" });
/*      */     if (this.isEncryptionEnabled) {
/*      */       call(paramUniRPCPacket1, paramUniRPCPacket2, this.currentEncryptionType, this.currentProxyConnectionID);
/*      */     } else {
/*      */       call(paramUniRPCPacket1, paramUniRPCPacket2, (byte)0, this.currentProxyConnectionID);
/*      */     } 
/*      */     this.logger.finer("Exit", new Object[] { "call" });
/*      */   }
/*      */   
/*      */   public void call(UniRPCPacket paramUniRPCPacket1, UniRPCPacket paramUniRPCPacket2, byte paramByte) throws UniRPCConnectionException {
/*      */     this.logger.finer("Enter", new Object[] { "call" });
/*      */     call(paramUniRPCPacket1, paramUniRPCPacket2, paramByte, this.currentProxyConnectionID);
/*      */     this.logger.finer("Exit", new Object[] { "call" });
/*      */   }
/*      */   
/*      */   public void call(UniRPCPacket paramUniRPCPacket1, UniRPCPacket paramUniRPCPacket2, byte paramByte, int paramInt) throws UniRPCConnectionException {
/*      */     this.logger.finer("Enter: aConnectionID = {0}", new Object[] { Integer.valueOf(paramInt), "call" });
/*      */     if (!equals(paramUniRPCPacket1.getConnection()) || !equals(paramUniRPCPacket2.getConnection()))
/*      */       throw new UniRPCConnectionException(81023); 
/*      */     synchronized (this.socket) {
/*      */       writePacketInternal(paramUniRPCPacket1, paramByte, paramInt);
/*      */       readPacketInternal(paramUniRPCPacket2);
/*      */     } 
/*      */     this.logger.finer("Exit", new Object[] { "call" });
/*      */   }
/*      */   
/*      */   public void close() throws UniRPCConnectionException {
/*      */     this.logger.finer("Enter", new Object[] { "close" });
/*      */     UniJava.uniLog("Enter UniRPCConnection::close()");
/*      */     try {
/*      */       this.socket.close();
/*      */     } catch (IOException iOException) {
/*      */       UniRPCConnectionException uniRPCConnectionException = new UniRPCConnectionException(81001);
/*      */       String str = uniRPCConnectionException.getMessage() + " Source: " + uniRPCConnectionException.getCause() + " Method: UniRPCConnection::close()";
/*      */       UniJava.uniLog(str);
/*      */       throw uniRPCConnectionException;
/*      */     } 
/*      */     this.isConnected = false;
/*      */     this.logger.finer("Exit", new Object[] { "close" });
/*      */     UniJava.uniLog("Exit UniRPCConnection::close()");
/*      */   }
/*      */   
/*      */   public void sconnect(UniSSLDescriptor paramUniSSLDescriptor) throws UniRPCConnectionException {
/*      */     this.logger.finer("Enter", new Object[] { "sconnect" });
/*      */     try {
/*      */       if (!this.isProxyConnection) {
/*      */         this.socket = new UniRPCSocket(this.currentHostAddress, this.currentPort, this.currentTimeoutSeconds * 1000);
/*      */       } else {
/*      */         this.socket = new UniRPCSocket(this.currentProxyAddress, this.currentProxyPort, this.currentTimeoutSeconds * 1000);
/*      */       } 
/*      */       this.socket.setSoTimeout(this.currentTimeoutSeconds * 1000);
/*      */       this.logger.finest("socket timeout = {0} * 1000 = {1}", new Object[] { Integer.valueOf(this.currentTimeoutSeconds), Integer.valueOf(this.currentTimeoutSeconds * 1000), "sconnect" });
/*      */       this.socket.setSoLinger(true, this.currentTimeoutSeconds);
/*      */       this.logger.finest("Socket Linger = {0}", new Object[] { Integer.valueOf(this.currentTimeoutSeconds), "sconnect" });
/*      */       this.socket.setTcpNoDelay(true);
/*      */       this.logger.finest("TcpNoDelay = true", new Object[] { "sconnect" });
/*      */       this.dataOut = new DataOutputStream(this.socket.getOutputStream());
/*      */       this.dataIn = new DataInputStream(this.socket.getInputStream());
/*      */       this.isClient = true;
/*      */       UniRPCPacket uniRPCPacket1 = new UniRPCPacket();
/*      */       UniRPCPacket uniRPCPacket2 = new UniRPCPacket();
/*      */       if (this.isProxyConnection) {
/*      */         uniRPCPacket1.setProxyHeader(new UniRPCPProxyHeader());
/*      */         uniRPCPacket2.setProxyHeader(new UniRPCPProxyHeader());
/*      */       } 
/*      */       uniRPCPacket1.setDebugLevel(this.debugLevel);
/*      */       uniRPCPacket2.setDebugLevel(this.debugLevel);
/*      */       uniRPCPacket1.setDebugWriter(this.debugWriter);
/*      */       uniRPCPacket2.setDebugWriter(this.debugWriter);
/*      */       if (this.isProxyConnection) {
/*      */         this.logger.finest("This is a proxy connection.", new Object[] { "sconnect" });
/*      */         setVersionCurrent(2);
/*      */         uniRPCPacket1.write(0, this.currentHost);
/*      */         uniRPCPacket1.write(1, this.currentPort);
/*      */         uniRPCPacket1.write(2, this.currentProxyToken);
/*      */         uniRPCPacket1.write(3, 1);
/*      */         this.logger.finest("Write to server: UniRpcVersxion = {0}, host = {1}, port = {2}, proxyToken = {3}, unirpcSecureSession = {4}", new Object[] { Integer.valueOf(2), this.currentHost, Integer.valueOf(this.currentPort), this.currentProxyToken, Integer.valueOf(1), "sconnect" });
/*      */         writePacketInternal(uniRPCPacket1, (byte)1, 0);
/*      */         readPacketInternal(uniRPCPacket2);
/*      */         try {
/*      */           int i = uniRPCPacket2.readInteger(0);
/*      */           if (i != 0) {
/*      */             if (i == 83000 || i == 83001 || i == 83002 || i == 83003)
/*      */               throw new UniRPCConnectionException("The proxy server login failed!", i); 
/*      */             throw new UniRPCConnectionException("The proxy server login failed! The returned error code=" + i + ".", 83000);
/*      */           } 
/*      */         } catch (UniRPCPacketException uniRPCPacketException) {
/*      */           throw new UniRPCConnectionException(81002);
/*      */         } 
/*      */         setVersionCurrent(1);
/*      */         this.versionPromotion = true;
/*      */       } 
/*      */       if (isProxyConnection()) {
/*      */         this.logger.finest("Proxy connection, unset proxy header", new Object[] { "sconnect" });
/*      */         uniRPCPacket2.unsetProxyHeader();
/*      */         uniRPCPacket1.unsetProxyHeader();
/*      */       } 
/*      */       this.logger.finest("Write current service = {0}", new Object[] { getService(), "sconnect" });
/*      */       uniRPCPacket1.write(0, this.currentService);
/*      */       uniRPCPacket1.write(1, 1);
/*      */       writePacketInternal(uniRPCPacket1, (byte)0, this.currentProxyConnectionID);
/*      */       readPacketInternal(uniRPCPacket2);
/*      */       try {
/*      */         int i;
/*      */         if (uniRPCPacket2.getArgumentCount() == 2) {
/*      */           i = uniRPCPacket2.readInteger(1);
/*      */           this.logger.finest("Argument count is 2: response = {0}", new Object[] { Integer.valueOf(i), "sconnect" });
/*      */           this.serverId = uniRPCPacket2.readString(0);
/*      */         } else {
/*      */           i = uniRPCPacket2.readInteger(0);
/*      */         } 
/*      */         if (i == 0) {
/*      */           this.logger.finest("Response is 0: isConnected = true, active = true", new Object[] { "sconnect" });
/*      */           this.isConnected = true;
/*      */           this.isActive = true;
/*      */         } else {
/*      */           throw new UniRPCConnectionException("UniRPCConnection failed to establish a connection with the remote host. The returned error code=" + i + ".", i);
/*      */         } 
/*      */       } catch (UniRPCPacketException uniRPCPacketException) {
/*      */         throw new UniRPCConnectionException(81002);
/*      */       } 
/*      */       if (!this.isProxyConnection) {
/*      */         this.logger.finest("Not proxy connection: host = {0}, port = {1}", new Object[] { this.currentHost, Integer.valueOf(this.currentPort), "sconnect" });
/*      */         this.socket.makeSecure(this.currentHost, this.currentPort, paramUniSSLDescriptor);
/*      */       } else {
/*      */         this.logger.finest("Proxy connection: host = {0}, port = {1}", new Object[] { this.currentProxyHost, Integer.valueOf(this.currentProxyPort), "sconnect" });
/*      */         this.socket.makeSecure(this.currentProxyHost, this.currentProxyPort, paramUniSSLDescriptor);
/*      */       } 
/*      */       this.dataOut = new DataOutputStream(this.socket.getOutputStream());
/*      */       this.dataIn = new DataInputStream(this.socket.getInputStream());
/*      */     } catch (IOException iOException) {
/*      */       throw new UniRPCConnectionException(81001);
/*      */     } catch (UniRPCPacketException uniRPCPacketException) {
/*      */       throw new UniRPCConnectionException(81002);
/*      */     } 
/*      */     this.logger.finer("Exit", new Object[] { "sconnect" });
/*      */   }
/*      */   
/*      */   public void espconnect(UniSSLDescriptor paramUniSSLDescriptor, boolean paramBoolean) throws UniRPCConnectionException {
/*      */     this.logger.finer("Enter: intsslflag = {0}", new Object[] { Boolean.valueOf(paramBoolean), "espconnect" });
/*      */     try {
/*      */       if (!this.isMultiplexed) {
/*      */         this.logger.finest("It's not multiplexed.", new Object[] { "espconnect" });
/*      */         if (!this.isProxyConnection)
/*      */           throw new UniRPCConnectionException(83004); 
/*      */         this.logger.finest("Create proxy socket: currentProxyAddress = {0}, currentProxyPort = {1}", new Object[] { this.currentProxyAddress, Integer.valueOf(this.currentProxyPort), "espconnect" });
/*      */         this.socket = new UniRPCSocket(this.currentProxyAddress, this.currentProxyPort, paramUniSSLDescriptor, true, this.currentTimeoutSeconds * 1000);
/*      */         this.socket.setSoTimeout(this.currentTimeoutSeconds * 1000);
/*      */         this.socket.setSoLinger(true, this.currentTimeoutSeconds);
/*      */         this.socket.setTcpNoDelay(true);
/*      */         this.logger.finest("socket timeout = {0}, linger = {1}, tcpNoDeplay = true", new Object[] { Integer.valueOf(this.currentTimeoutSeconds * 1000), Integer.valueOf(this.currentTimeoutSeconds), "espconnect" });
/*      */         this.dataOut = new DataOutputStream(this.socket.getOutputStream());
/*      */         this.dataIn = new DataInputStream(this.socket.getInputStream());
/*      */       } 
/*      */       this.isClient = true;
/*      */       UniRPCPacket uniRPCPacket1 = new UniRPCPacket();
/*      */       UniRPCPacket uniRPCPacket2 = new UniRPCPacket();
/*      */       uniRPCPacket1.setProxyHeader(new UniRPCPProxyHeader());
/*      */       uniRPCPacket2.setProxyHeader(new UniRPCPProxyHeader());
/*      */       uniRPCPacket1.setDebugLevel(this.debugLevel);
/*      */       uniRPCPacket2.setDebugLevel(this.debugLevel);
/*      */       uniRPCPacket1.setDebugWriter(this.debugWriter);
/*      */       uniRPCPacket2.setDebugWriter(this.debugWriter);
/*      */       synchronized (this.socket) {
/*      */         setVersionCurrent(2);
/*      */         uniRPCPacket1.write(0, this.currentHost);
/*      */         uniRPCPacket1.write(1, this.currentPort);
/*      */         uniRPCPacket1.write(2, this.currentProxyToken);
/*      */         this.logger.finest("Write currentHost={0}, currentPort={1}, currentProxyToken={2}", new Object[] { this.currentHost, Integer.valueOf(this.currentPort), this.currentProxyToken, "espconnect" });
/*      */         if (!paramBoolean) {
/*      */           this.logger.finest("Write non secure session", new Object[] { "espconnect" });
/*      */           uniRPCPacket1.write(3, 0);
/*      */         } else {
/*      */           this.logger.finest("Write secure session.", new Object[] { "espconnect" });
/*      */           uniRPCPacket1.write(3, 1);
/*      */         } 
/*      */         writePacketInternal(uniRPCPacket1, (byte)1, 0);
/*      */         readPacketInternal(uniRPCPacket2);
/*      */         try {
/*      */           int i = uniRPCPacket2.readInteger(0);
/*      */           if (i == 0) {
/*      */             this.isConnected = true;
/*      */             this.isActive = true;
/*      */             int j = uniRPCPacket2.readInteger(1);
/*      */             this.currentProxyConnectionID = j;
/*      */             this.logger.finest("Response = 0, isConnected = true, isActive = true, connectionID = {0}", new Object[] { Integer.valueOf(j), "espconnect" });
/*      */           } else {
/*      */             if (i == 83000 || i == 83001 || i == 83002 || i == 83003)
/*      */               throw new UniRPCConnectionException("The proxy server login failed!", i); 
/*      */             throw new UniRPCConnectionException("The proxy server login failed! The returned error code=" + i + ".", 83000);
/*      */           } 
/*      */         } catch (UniRPCPacketException uniRPCPacketException) {
/*      */           throw new UniRPCConnectionException(81002);
/*      */         } 
/*      */         setVersionCurrent(1);
/*      */         this.versionPromotion = true;
/*      */         uniRPCPacket1.write(0, this.currentService);
/*      */         this.logger.finest("Write service = {0}", new Object[] { getService(), "espconnect" });
/*      */         writePacketInternal(uniRPCPacket1, (byte)0, this.currentProxyConnectionID);
/*      */         readPacketInternal(uniRPCPacket2);
/*      */       } 
/*      */       try {
/*      */         int i;
/*      */         if (uniRPCPacket2.getArgumentCount() == 2) {
/*      */           i = uniRPCPacket2.readInteger(1);
/*      */         } else {
/*      */           i = uniRPCPacket2.readInteger(0);
/*      */         } 
/*      */         if (i == 0) {
/*      */           this.isConnected = true;
/*      */           this.isActive = true;
/*      */         } else {
/*      */           throw new UniRPCConnectionException("UniRPCConnection failed to establish a connection with the remote host. The returned error code=" + i + ".", i);
/*      */         } 
/*      */       } catch (UniRPCPacketException uniRPCPacketException) {
/*      */         throw new UniRPCConnectionException(81002);
/*      */       } 
/*      */     } catch (IOException iOException) {
/*      */       throw new UniRPCConnectionException(81002);
/*      */     } catch (UniRPCPacketException uniRPCPacketException) {
/*      */       throw new UniRPCConnectionException(81002);
/*      */     } 
/*      */     this.logger.finer("Exit", new Object[] { "espconnect" });
/*      */   }
/*      */   
/*      */   public void connectInternal(int paramInt) throws UniRPCConnectionException {
/*      */     this.logger.finer("Enter: resposneIndex = {0}", new Object[] { Integer.valueOf(paramInt), "connectInternal" });
/*      */     try {
/*      */       if (!this.isMultiplexed) {
/*      */         this.logger.finest("It's not multiplexed.", new Object[] { "connectInternal" });
/*      */         if (!this.isProxyConnection) {
/*      */           this.logger.finest("Not proxyConnection: currentHostAddress = {0} currentPort = {1}", new Object[] { this.currentHostAddress, Integer.valueOf(this.currentPort), "connectInternal" });
/*      */           this.socket = new UniRPCSocket(this.currentHostAddress, this.currentPort, this.currentTimeoutSeconds * 1000);
/*      */         } else {
/*      */           this.logger.finest("ProxyConnection: currentProxyAddress = {0} currentProxyPort = {1}", new Object[] { this.currentProxyAddress, Integer.valueOf(this.currentProxyPort), "connectInternal" });
/*      */           this.socket = new UniRPCSocket(this.currentProxyAddress, this.currentProxyPort, this.currentTimeoutSeconds * 1000);
/*      */         } 
/*      */         this.socket.setSoTimeout(this.currentTimeoutSeconds * 1000);
/*      */         this.socket.setSoLinger(true, this.currentTimeoutSeconds);
/*      */         this.socket.setTcpNoDelay(true);
/*      */         this.logger.finest("Socket timeout = {0}, socket linger = {1}, tcpNoDelay = true", new Object[] { Integer.valueOf(this.currentTimeoutSeconds * 1000), Integer.valueOf(this.currentTimeoutSeconds), "connectInternal" });
/*      */         this.dataOut = new DataOutputStream(this.socket.getOutputStream());
/*      */         this.dataIn = new DataInputStream(this.socket.getInputStream());
/*      */       } 
/*      */       this.isClient = true;
/*      */       UniRPCPacket uniRPCPacket1 = new UniRPCPacket();
/*      */       UniRPCPacket uniRPCPacket2 = new UniRPCPacket();
/*      */       if (this.isProxyConnection) {
/*      */         uniRPCPacket1.setProxyHeader(new UniRPCPProxyHeader());
/*      */         uniRPCPacket2.setProxyHeader(new UniRPCPProxyHeader());
/*      */         this.logger.finest("Proxy Connection, setProxyheader for in/out packet.", new Object[] { "connectInternal" });
/*      */       } 
/*      */       uniRPCPacket1.setDebugLevel(this.debugLevel);
/*      */       uniRPCPacket2.setDebugLevel(this.debugLevel);
/*      */       uniRPCPacket1.setDebugWriter(this.debugWriter);
/*      */       uniRPCPacket2.setDebugWriter(this.debugWriter);
/*      */       synchronized (this.socket) {
/*      */         if (this.isProxyConnection) {
/*      */           setVersionCurrent(2);
/*      */           uniRPCPacket1.write(0, this.currentHost);
/*      */           uniRPCPacket1.write(1, this.currentPort);
/*      */           uniRPCPacket1.write(2, this.currentProxyToken);
/*      */           uniRPCPacket1.write(3, 0);
/*      */           this.logger.finest("Proxy connection: currentHost = {0}, currentPort = {1}, currentProxyToken = {2}, nonsecure session", new Object[] { this.currentHost, Integer.valueOf(this.currentPort), this.currentProxyToken, "connectInternal" });
/*      */           writePacketInternal(uniRPCPacket1, (byte)1, 0);
/*      */           readPacketInternal(uniRPCPacket2);
/*      */           try {
/*      */             int i = uniRPCPacket2.readInteger(0);
/*      */             if (i == 0) {
/*      */               this.isConnected = true;
/*      */               this.isActive = true;
/*      */               int j = uniRPCPacket2.readInteger(1);
/*      */               this.currentProxyConnectionID = j;
/*      */               this.logger.finest("Response is 0: isConnected = true, isActive = true connectionID = {0}", new Object[] { Integer.valueOf(j), "connectInternal" });
/*      */             } else {
/*      */               if (i == 83000 || i == 83001 || i == 83002 || i == 83003)
/*      */                 throw new UniRPCConnectionException("The proxy server login failed!", i); 
/*      */               throw new UniRPCConnectionException("The proxy server login failed! The returned error code=" + i + ".", 83000);
/*      */             } 
/*      */           } catch (UniRPCPacketException uniRPCPacketException) {
/*      */             throw new UniRPCConnectionException(81002);
/*      */           } 
/*      */           setVersionCurrent(1);
/*      */           this.versionPromotion = true;
/*      */         } 
/*      */         uniRPCPacket1.write(0, this.currentService);
/*      */         this.logger.finest("Write current service = {0}", new Object[] { getService(), "connectInternal" });
/*      */         writePacketInternal(uniRPCPacket1, (byte)0, this.currentProxyConnectionID);
/*      */         readPacketInternal(uniRPCPacket2);
/*      */       } 
/*      */       try {
/*      */         int i;
/*      */         if (uniRPCPacket2.getArgumentCount() == 2) {
/*      */           i = uniRPCPacket2.readInteger(1);
/*      */           this.serverId = uniRPCPacket2.readString(0);
/*      */           this.logger.finest("argumentcount = 2, response = {0} serverId = {1}", new Object[] { Integer.valueOf(i), this.serverId, "connectInternal" });
/*      */         } else {
/*      */           i = uniRPCPacket2.readInteger(paramInt);
/*      */         } 
/*      */         if (i == 0) {
/*      */           this.isConnected = true;
/*      */           this.isActive = true;
/*      */         } else {
/*      */           throw new UniRPCConnectionException("UniRPCConnection failed to establish a connection with the remote host. The returned error code=" + i + ".", i);
/*      */         } 
/*      */       } catch (UniRPCPacketException uniRPCPacketException) {
/*      */         throw new UniRPCConnectionException(81002);
/*      */       } 
/*      */     } catch (IOException iOException) {
/*      */       throw new UniRPCConnectionException(81002);
/*      */     } catch (UniRPCPacketException uniRPCPacketException) {
/*      */       throw new UniRPCConnectionException(81002);
/*      */     } 
/*      */     this.logger.finer("Exit", new Object[] { "connectInternal" });
/*      */   }
/*      */   
/*      */   public void connect() throws UniRPCConnectionException {
/*      */     this.logger.finer("Enter", new Object[] { "connect" });
/*      */     UniJava.uniLog("Enter UniRPCConnection::connect()");
/*      */     connectInternal(0);
/*      */     UniJava.uniLog("Exit UniRPCConnection::connect()");
/*      */     this.logger.finer("Exit", new Object[] { "connect" });
/*      */   }
/*      */   
/*      */   public void connect(int paramInt) throws UniRPCConnectionException {
/*      */     this.logger.finer("Enter: responseIndex = {0}", new Object[] { Integer.valueOf(paramInt), "connect" });
/*      */     UniJava.uniLog("Enter UniRPCConnection::connect(int responseIndex)");
/*      */     connectInternal(paramInt);
/*      */     UniJava.uniLog("Exit UniRPCConnection::connect(int responseIndex)");
/*      */     this.logger.finer("Exit", new Object[] { "connect" });
/*      */   }
/*      */   
/*      */   public void disableEncryption() {
/*      */     this.logger.finer("Enter", new Object[] { "disableEncryption" });
/*      */     UniJava.uniLog("Enter UniRPCConnection::disableEncryption()");
/*      */     this.isEncryptionEnabled = false;
/*      */     this.logger.finer("Exit", new Object[] { "disableEncryption" });
/*      */     UniJava.uniLog("Exit UniRPCConnection::disableEncryption()");
/*      */   }
/*      */   
/*      */   public boolean isServerAlive() {
/*      */     this.logger.finer("Enter", new Object[] { "isServerAlive" });
/*      */     boolean bool = this.socket.isServerAlive();
/*      */     this.logger.finer("Exit: isAlive = {0}", new Object[] { Boolean.valueOf(bool), "isServerAlive" });
/*      */     return bool;
/*      */   }
/*      */   
/*      */   public void enableEncryption() throws UniRPCConnectionException {
/*      */     this.logger.finer("Etner", new Object[] { "enableEncryption" });
/*      */     UniJava.uniLog("Enter UniRPCConnection::enableEncryption()");
/*      */     if (isEncryptionSupported()) {
/*      */       this.isEncryptionEnabled = true;
/*      */     } else {
/*      */       UniRPCConnectionException uniRPCConnectionException = new UniRPCConnectionException(81025);
/*      */       String str = uniRPCConnectionException.getMessage() + " Source: " + uniRPCConnectionException.getCause() + " Method: UniRPCConnection::enableEncryption()";
/*      */       UniJava.uniLog(str);
/*      */       throw uniRPCConnectionException;
/*      */     } 
/*      */     UniJava.uniLog("Exit UniRPCConnection::enableEncryption()");
/*      */     this.logger.finer("Exit", new Object[] { "enableEncryption" });
/*      */   }
/*      */   
/*      */   public int getCompressionThreshold() {
/*      */     return this.currentCompressionThreshold;
/*      */   }
/*      */   
/*      */   public byte getEncryptionType() {
/*      */     return this.currentEncryptionType;
/*      */   }
/*      */   
/*      */   public String getHost() {
/*      */     return this.currentHostAddress.getHostName();
/*      */   }
/*      */   
/*      */   public InetAddress getHostAddress() {
/*      */     return this.currentHostAddress;
/*      */   }
/*      */   
/*      */   public int getPort() {
/*      */     return this.currentPort;
/*      */   }
/*      */   
/*      */   public String getProxyHost() {
/*      */     return this.currentProxyAddress.getHostName();
/*      */   }
/*      */   
/*      */   public InetAddress getProxyAddress() {
/*      */     return this.currentProxyAddress;
/*      */   }
/*      */   
/*      */   public int getProxyConnectionID() {
/*      */     return this.currentProxyConnectionID;
/*      */   }
/*      */   
/*      */   public int getProxyPort() {
/*      */     return this.currentProxyPort;
/*      */   }
/*      */   
/*      */   public String getProxyToken() {
/*      */     return this.currentProxyToken;
/*      */   }
/*      */   
/*      */   public String getService() {
/*      */     return new String(this.currentService);
/*      */   }
/*      */   
/*      */   public int getTimeoutSeconds() {
/*      */     return this.currentTimeoutSeconds;
/*      */   }
/*      */   
/*      */   public int getTransportType() {
/*      */     return this.currentTransportType;
/*      */   }
/*      */   
/*      */   public boolean isActive() {
/*      */     return this.isActive;
/*      */   }
/*      */   
/*      */   public boolean isConnected() {
/*      */     return this.isConnected;
/*      */   }
/*      */   
/*      */   public boolean isProxyConnection() {
/*      */     return this.isProxyConnection;
/*      */   }
/*      */   
/*      */   public int getSSLMode() {
/*      */     return this.sslMode;
/*      */   }
/*      */   
/*      */   public UniRPCPacket packet() throws UniRPCConnectionException {
/*      */     try {
/*      */       return new UniRPCPacket(this);
/*      */     } catch (UniRPCPacketException uniRPCPacketException) {
/*      */       throw new UniRPCConnectionException(uniRPCPacketException.getErrorCode());
/*      */     } 
/*      */   }
/*      */   
/*      */   public void readPacket(UniRPCPacket paramUniRPCPacket) throws UniRPCConnectionException {
/*      */     this.logger.finer("Enter", new Object[] { "readPacket" });
/*      */     if (this.isMultiplexed)
/*      */       throw new UniRPCConnectionException("You can't use readPacket() on a multiplexed connection.", 81024); 
/*      */     if (!equals(paramUniRPCPacket.getConnection()))
/*      */       throw new UniRPCConnectionException("This packet was created with a different connection.", 81023); 
/*      */     synchronized (this.socket) {
/*      */       UniJava.uniLog("Enter UniRPCConnection::readPacket( UniRPCPacket anInPacket )");
/*      */       readPacketInternal(paramUniRPCPacket);
/*      */       UniJava.uniLog("Exit UniRPCConnection::readPacket( UniRPCPacket anInPacket )");
/*      */     } 
/*      */     this.logger.finer("Exit", new Object[] { "readPacket" });
/*      */   }
/*      */   
/*      */   public void readPacketSpoofProxy(UniRPCPacket paramUniRPCPacket) throws UniRPCConnectionException {
/*      */     this.logger.finer("Enter", new Object[] { "readPacketSpoofProxy" });
/*      */     if (!equals(paramUniRPCPacket.getConnection()))
/*      */       throw new UniRPCConnectionException("This packets was created with a different connection.", 81023); 
/*      */     if (this.isProxyConnection && this.sslMode != 1 && this.sslMode != 3) {
/*      */       this.logger.finest("A proxy connection, proxy connection id={0}", new Object[] { Integer.valueOf(this.currentProxyConnectionID), "readPacketSpoofProxy" });
/*      */       UniRPCPProxyHeader uniRPCPProxyHeader = new UniRPCPProxyHeader();
/*      */       uniRPCPProxyHeader.writeHeaderType(10000);
/*      */       uniRPCPProxyHeader.writeConnection(this.currentProxyConnectionID);
/*      */       uniRPCPProxyHeader.setLength(0);
/*      */       try {
/*      */         synchronized (this.socket) {
/*      */           uniRPCPProxyHeader.send(this.dataOut);
/*      */           readPacketInternal(paramUniRPCPacket);
/*      */         } 
/*      */       } catch (UniRPCPacketException uniRPCPacketException) {
/*      */         throw new UniRPCConnectionException(uniRPCPacketException.getMessage(), 81023);
/*      */       } 
/*      */     } else {
/*      */       synchronized (this.socket) {
/*      */         readPacketInternal(paramUniRPCPacket);
/*      */       } 
/*      */     } 
/*      */     this.logger.finer("Exit", new Object[] { "readPacketSpoofProxy" });
/*      */   }
/*      */   
/*      */   public void setCompressionThreshold(int paramInt) {
/*      */     this.currentCompressionThreshold = paramInt;
/*      */   }
/*      */   
/*      */   public void setEncryptionType(byte paramByte) throws UniRPCConnectionException {
/*      */     this.logger.finer("Enter: aType = {0}", new Object[] { Byte.valueOf(paramByte), "setEncryptionType" });
/*      */     if (paramByte == 0 || paramByte == 1) {
/*      */       this.currentEncryptionType = paramByte;
/*      */     } else {
/*      */       UniRPCConnectionException uniRPCConnectionException = new UniRPCConnectionException("This type of encryption is not supported on this connection", 81025);
/*      */       String str = uniRPCConnectionException.getMessage() + " Source: " + uniRPCConnectionException.getCause() + " Method: UniRPCConnection::setEncryptionType( byte aType )";
/*      */       UniJava.uniLog(str);
/*      */       throw uniRPCConnectionException;
/*      */     } 
/*      */     this.logger.finer("Exit", new Object[] { "setEncryptionType" });
/*      */   }
/*      */   
/*      */   public void setHost(String paramString) throws UniRPCConnectionException {
/*      */     this.logger.finer("Enter: aHost = {0}", new Object[] { paramString, "setHost" });
/*      */     if (isConnected()) {
/*      */       UniRPCConnectionException uniRPCConnectionException = new UniRPCConnectionException("This method can't be used on a connected connection", 81023);
/*      */       String str = uniRPCConnectionException.getMessage() + " Source: " + uniRPCConnectionException.getCause() + " Method: UniRPCConnection::setHost( String aHost )";
/*      */       UniJava.uniLog(str);
/*      */       throw uniRPCConnectionException;
/*      */     } 
/*      */     this.currentHost = new String(paramString);
/*      */     if (!this.isProxyConnection) {
/*      */       this.logger.finest("Not a proxy connection.", new Object[] { "setHost" });
/*      */       try {
/*      */         this.currentHostAddress = InetAddress.getByName(this.currentHost);
/*      */         this.logger.finest("Get currentHostAddress = {0}", new Object[] { this.currentHostAddress.getHostAddress(), "setHost" });
/*      */       } catch (UnknownHostException unknownHostException) {
/*      */         UniRPCConnectionException uniRPCConnectionException = new UniRPCConnectionException(unknownHostException.getMessage(), 81011);
/*      */         String str = uniRPCConnectionException.getMessage() + " Source: " + uniRPCConnectionException.getCause() + " Method: UniRPCConnection::setHost( String aHost )";
/*      */         UniJava.uniLog(str);
/*      */         throw uniRPCConnectionException;
/*      */       } 
/*      */     } 
/*      */     this.logger.finest("Exit", new Object[] { "setHost" });
/*      */   }
/*      */   
/*      */   public void setPort(int paramInt) throws UniRPCConnectionException {
/*      */     if (isConnected()) {
/*      */       UniRPCConnectionException uniRPCConnectionException = new UniRPCConnectionException("This method can't be used on a connected connection", 81023);
/*      */       UniJava.uniLog("Set Property UniRPCConnection::port " + uniRPCConnectionException.getMessage());
/*      */       throw uniRPCConnectionException;
/*      */     } 
/*      */     this.currentPort = paramInt;
/*      */   }
/*      */   
/*      */   public void setProxyConnectionID(int paramInt) throws UniRPCConnectionException {
/*      */     if (!isProxyConnection())
/*      */       throw new UniRPCConnectionException("This method has no effect when used with a non proxy connection.", 81023); 
/*      */     this.currentProxyConnectionID = paramInt;
/*      */   }
/*      */   
/*      */   public void setProxyHost(String paramString) throws UniRPCConnectionException {
/*      */     this.logger.finer("Enter: aProxyServer = {0}", new Object[] { paramString, "setProxyHost" });
/*      */     if (isConnected())
/*      */       throw new UniRPCConnectionException("This method can't be used on a connected connection", 81023); 
/*      */     this.currentProxyHost = paramString;
/*      */     try {
/*      */       this.currentProxyAddress = InetAddress.getByName(this.currentProxyHost);
/*      */       this.logger.finest("Get current proxy address = {0}", new Object[] { this.currentProxyAddress.getHostAddress(), "setProxyHost" });
/*      */     } catch (UnknownHostException unknownHostException) {
/*      */       this.isProxyConnection = false;
/*      */       throw new UniRPCConnectionException(unknownHostException.getMessage(), 81011);
/*      */     } 
/*      */     if (this.currentProxyPort > -1) {
/*      */       this.isProxyConnection = true;
/*      */       this.logger.finest("isProxyConntion is true.", new Object[] { "setProxyHost" });
/*      */     } 
/*      */     this.logger.finer("Exit", new Object[] { "setProxyHost" });
/*      */   }
/*      */   
/*      */   public void setProxyPort(int paramInt) throws UniRPCConnectionException {
/*      */     this.logger.finer("Enter: aProxyPort = {0}", new Object[] { Integer.valueOf(paramInt), "setProxyPort" });
/*      */     if (isConnected())
/*      */       throw new UniRPCConnectionException("This method can't be used on a connected connection", 81023); 
/*      */     this.currentProxyPort = paramInt;
/*      */     if (this.currentProxyHost != "" && paramInt > -1) {
/*      */       this.isProxyConnection = true;
/*      */       this.logger.finest("isProxyConntion is true.", new Object[] { "setProxyPort" });
/*      */     } 
/*      */     this.logger.finer("Exit", new Object[] { "setProxyPort" });
/*      */   }
/*      */   
/*      */   public void setProxyToken(String paramString) throws UniRPCConnectionException {
/*      */     this.logger.finer("Enter: aProxyToken = {0}", new Object[] { paramString, "setProxyToken" });
/*      */     if (isConnected())
/*      */       throw new UniRPCConnectionException("This method can't be used on a connected connection", 81023); 
/*      */     this.currentProxyToken = paramString;
/*      */     this.logger.finer("Exit", new Object[] { "setProxyToken" });
/*      */   }
/*      */   
/*      */   public void setService(String paramString) throws UniRPCConnectionException {
/*      */     this.logger.finer("Enter: aService = {0}", new Object[] { paramString, "setService" });
/*      */     if (isConnected()) {
/*      */       UniRPCConnectionException uniRPCConnectionException = new UniRPCConnectionException("This method can't be used on a connected connection", 81023);
/*      */       String str = "Set Property UniRPCConnection::service " + uniRPCConnectionException.getMessage();
/*      */       UniJava.uniLog(str);
/*      */       throw uniRPCConnectionException;
/*      */     } 
/*      */     this.currentService = paramString.toCharArray();
/*      */     this.logger.finer("Exit", new Object[] { "setService" });
/*      */   }
/*      */   
/*      */   public void setTimeoutSeconds(int paramInt) throws UniRPCConnectionException {
/*      */     this.currentTimeoutSeconds = paramInt;
/*      */     try {
/*      */       if (this.socket != null)
/*      */         this.socket.setSoTimeout(this.currentTimeoutSeconds * 1000); 
/*      */     } catch (SocketException socketException) {
/*      */       UniRPCConnectionException uniRPCConnectionException = new UniRPCConnectionException(socketException.getMessage(), 81009);
/*      */       String str = "Set Property UniRPCConnection::TimeoutSeconds " + uniRPCConnectionException.getMessage();
/*      */       UniJava.uniLog(str);
/*      */       throw uniRPCConnectionException;
/*      */     } 
/*      */   }
/*      */   
/*      */   public void setTransportType(int paramInt) throws UniRPCConnectionException {
/*      */     if (isConnected()) {
/*      */       UniRPCConnectionException uniRPCConnectionException = new UniRPCConnectionException("This method can't be used on a connected connection", 81023);
/*      */       String str = "Set Property UniRPCConnection::TransportType " + uniRPCConnectionException.getMessage();
/*      */       UniJava.uniLog(str);
/*      */       throw uniRPCConnectionException;
/*      */     } 
/*      */     this.currentTransportType = paramInt;
/*      */   }
/*      */   
/*      */   public void writePacket(UniRPCPacket paramUniRPCPacket) throws UniRPCConnectionException {
/*      */     this.logger.finer("Enter", new Object[] { "writePacket" });
/*      */     UniJava.uniLog("Enter UniRPCConnection::writePacket( UniRPCPacket anOutPacket )");
/*      */     if (this.isClient) {
/*      */       this.logger.finest("isClient is true, currentEncryptionType = {0}", new Object[] { Byte.valueOf(this.currentEncryptionType), "writePacket" });
/*      */       UniJava.uniLog("UniRPCConnection::writePacket isClient is true");
/*      */       writePacket(paramUniRPCPacket, this.currentEncryptionType);
/*      */     } else {
/*      */       this.logger.finest("isClient is false, lastEncryptionType = {0}", new Object[] { Byte.valueOf(this.lastEncryptionType), "writePacket" });
/*      */       UniJava.uniLog("UniRPCConnection::writePacket isClient is false");
/*      */       writePacket(paramUniRPCPacket, this.lastEncryptionType);
/*      */     } 
/*      */     this.logger.finer("Exit", new Object[] { "writePacket" });
/*      */     UniJava.uniLog("Exit UniRPCConnection::writePacket");
/*      */   }
/*      */   
/*      */   public void writePacket(UniRPCPacket paramUniRPCPacket, byte paramByte) throws UniRPCConnectionException {
/*      */     this.logger.finer("Enter: anEncryptionType = {0}", new Object[] { Byte.valueOf(paramByte), "writePacket" });
/*      */     UniJava.uniLog("Enter UniRPCConnection::writePacket( UniRPCPacket anOutPacket, byte anEncryptionType )");
/*      */     if (this.isMultiplexed) {
/*      */       UniRPCConnectionException uniRPCConnectionException = new UniRPCConnectionException("You can't use writePacket() on a multiplexed connection.", 81024);
/*      */       String str = uniRPCConnectionException.getMessage() + " Source: " + uniRPCConnectionException.getCause() + " Method: writePacket( UniRPCPacket anOutPacket, byte anEncryptionType )";
/*      */       UniJava.uniLog(str);
/*      */       throw uniRPCConnectionException;
/*      */     } 
/*      */     if (!equals(paramUniRPCPacket.getConnection())) {
/*      */       UniRPCConnectionException uniRPCConnectionException = new UniRPCConnectionException("This packets was created with a different connection.", 81023);
/*      */       String str = uniRPCConnectionException.getMessage() + " Source: " + uniRPCConnectionException.getCause() + " Method: writePacket( UniRPCPacket anOutPacket, byte anEncryptionType )";
/*      */       UniJava.uniLog(str);
/*      */       throw uniRPCConnectionException;
/*      */     } 
/*      */     synchronized (this.socket) {
/*      */       writePacketInternal(paramUniRPCPacket, paramByte, this.currentProxyConnectionID);
/*      */     } 
/*      */     UniJava.uniLog("Exit UniRPCConnection::writePacket( UniRPCPacket anOutPacket, byte anEncryptionType )");
/*      */     this.logger.finer("Exit", new Object[] { "writePacket" });
/*      */   }
/*      */   
/*      */   public boolean getRPCError() {
/*      */     return this.isRPCError;
/*      */   }
/*      */   
/*      */   public void setRPCError(boolean paramBoolean) {
/*      */     this.isRPCError = paramBoolean;
/*      */   }
/*      */   
/*      */   private void readPacketInternal(UniRPCPacket paramUniRPCPacket) throws UniRPCConnectionException {
/*      */     this.logger.finer("Enter", new Object[] { "readPacketInternal" });
/*      */     try {
/*      */       paramUniRPCPacket.receive(this.dataIn);
/*      */       if (!this.isClient) {
/*      */         this.logger.finest("This is not a client read.", new Object[] { "readPacketInternal" });
/*      */         this.lastEncryptionType = paramUniRPCPacket.getEncryptionType();
/*      */         this.logger.finest("lastEncryptionType = {0}", new Object[] { Byte.valueOf(this.lastEncryptionType), "readPacketInternal" });
/*      */       } 
/*      */       if (this.versionPromotion) {
/*      */         this.logger.finest("versionPromotion is true", new Object[] { "readPacketInternal" });
/*      */         int i = paramUniRPCPacket.getMessage().readHeaderVersion();
/*      */         int j = paramUniRPCPacket.getMessage().readHeaderVersionHighest();
/*      */         this.logger.finest("tmpVersion = {0}, tmpHighVersion = {1}", new Object[] { Integer.valueOf(i), Integer.valueOf(j), "readPacketInternal" });
/*      */         if (2 <= j) {
/*      */           if (2 >= i) {
/*      */             this.currentVersion = 2;
/*      */           } else {
/*      */             throw new UniRPCConnectionException("Incompatible RPC transport layers", 81005);
/*      */           } 
/*      */         } else if (1 <= j) {
/*      */           this.currentVersion = j;
/*      */         } else {
/*      */           this.currentVersion = 1;
/*      */         } 
/*      */         if (this.isProxyConnection && this.sslMode != 1 && this.sslMode != 3) {
/*      */           i = paramUniRPCPacket.getProxyHeader().readHeaderVersion();
/*      */           j = paramUniRPCPacket.getProxyHeader().readHeaderVersionHighest();
/*      */           this.logger.finest("Proxy connection: tmpVersion = {0}, tmpHighVersion = {1}", new Object[] { Integer.valueOf(i), Integer.valueOf(j), "readPacketInternal" });
/*      */           if (2 <= j) {
/*      */             if (2 >= i) {
/*      */               this.currentVersionProxy = 2;
/*      */             } else {
/*      */               throw new UniRPCConnectionException("Incompatible RPC transport layers", 81005);
/*      */             } 
/*      */           } else if (1 <= j) {
/*      */             this.currentVersionProxy = j;
/*      */           } else {
/*      */             throw new UniRPCConnectionException("Incompatible RPC transport layers", 81005);
/*      */           } 
/*      */         } 
/*      */         this.versionPromotion = false;
/*      */         this.logger.finest("Set versionPromotion false.", new Object[] { "readPacketInternal" });
/*      */       } 
/*      */     } catch (UniRPCPacketException uniRPCPacketException) {
/*      */       UniJava.uniLog("UniRPCConnection::readPacketInternal( UniRPCPacket anInPacket ) " + uniRPCPacketException.getMessage() + uniRPCPacketException.getStackTrace());
/*      */       throw new UniRPCConnectionException(uniRPCPacketException.getMessage(), uniRPCPacketException.getErrorCode());
/*      */     } 
/*      */     this.logger.finer("Exit", new Object[] { "readPacketInternal" });
/*      */   }
/*      */   
/*      */   private void writePacketInternal(UniRPCPacket paramUniRPCPacket, byte paramByte, int paramInt) throws UniRPCConnectionException {
/*      */     this.logger.finer("Enter: anEncryptionType = {0} aConnectionID = {1}", new Object[] { Byte.valueOf(paramByte), Integer.valueOf(paramInt), "writePacketInternal" });
/*      */     if (paramByte != 0 && (!isEncryptionSupported() || paramByte != 1)) {
/*      */       UniRPCConnectionException uniRPCConnectionException = new UniRPCConnectionException("Encryption or this type of encryption is not supported on this connection.", 81025);
/*      */       String str = "UniRPCConnection::writePacketInternal() " + uniRPCConnectionException.getMessage();
/*      */       UniJava.uniLog(str);
/*      */       throw uniRPCConnectionException;
/*      */     } 
/*      */     try {
/*      */       paramUniRPCPacket.send(this.dataOut, paramByte, paramInt);
/*      */     } catch (UniRPCPacketException uniRPCPacketException) {
/*      */       String str = "UniRPCConnection::writePacketInternal() " + uniRPCPacketException.getMessage();
/*      */       UniJava.uniLog(str);
/*      */       throw new UniRPCConnectionException(uniRPCPacketException.getMessage(), uniRPCPacketException.getErrorCode());
/*      */     } 
/*      */     this.logger.finer("Exit", new Object[] { "writePacketInternal" });
/*      */   }
/*      */   
/*      */   public String getServerId() {
/*      */     return this.serverId;
/*      */   }
/*      */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\unirpc\UniRPCConnection.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */