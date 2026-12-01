/*      */ package asjava.uniobjects;
/*      */ 
/*      */ import asjava.uniclientlibs.UniConnection;
/*      */ import asjava.uniclientlibs.UniConnectionException;
/*      */ import asjava.uniclientlibs.UniDataSet;
/*      */ import asjava.uniclientlibs.UniDynArray;
/*      */ import asjava.uniclientlibs.UniException;
/*      */ import asjava.uniclientlibs.UniString;
/*      */ import asjava.uniclientlibs.UniStringException;
/*      */ import asjava.uniclientlibs.UniTokens;
/*      */ import asjava.unirpc.UniRPCConnection;
/*      */ import asjava.unirpc.UniRPCException;
/*      */ import asjava.unirpc.UniRPCPacket;
/*      */ import java.io.ByteArrayInputStream;
/*      */ import java.io.InputStreamReader;
/*      */ import java.net.InetAddress;
/*      */ import java.net.UnknownHostException;
/*      */ import java.util.Date;
/*      */ import java.util.Locale;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class UniSession
/*      */   extends UniConnection
/*      */   implements Cloneable
/*      */ {
/*      */   protected UniTransaction uniTransaction;
/*      */   protected UniCommand uniCommand;
/*      */   protected UniNLSlocale uniNLSLocale;
/*      */   protected UniNLSmap uniNLSMap;
/*      */   protected String[] atVariableArray;
/*      */   private int blockingStrategy;
/*      */   private int lockStrategy;
/*      */   private int releaseStrategy;
/*      */   private int uniReturnCode;
/*      */   private int numOpenFiles;
/*      */   private int uniStatus;
/*      */   private UniSSLDescriptor uSSLD;
/*      */   private int sslMode;
/*      */   private final String MAC_ADDRESS = "JAVA";
/*      */   private final String DEVICE_NAME = "unknown host";
/*      */   private boolean pooledSession;
/*      */   private Date creationTime;
/*      */   private Date freedTime;
/*      */   private boolean isIgnoreDeviceLicense;
/*      */   private String altDeviceName;
/*      */   private String lastServerError;
/*      */   
/*      */   public UniSession() {
/* 2076 */     this.uniTransaction = null;
/* 2077 */     this.uniCommand = null;
/* 2078 */     this.uniNLSLocale = null;
/* 2079 */     this.uniNLSMap = null;
/*      */     
/* 2081 */     this.blockingStrategy = 2;
/* 2082 */     this.lockStrategy = 0;
/* 2083 */     this.releaseStrategy = 12;
/* 2084 */     this.uniReturnCode = 0;
/* 2085 */     this.numOpenFiles = 0;
/* 2086 */     this.uniStatus = 0;
/* 2087 */     this.uSSLD = null;
/* 2088 */     this.sslMode = 0;
/* 2089 */     this.MAC_ADDRESS = "JAVA";
/* 2090 */     this.DEVICE_NAME = "unknown host";
/* 2091 */     this.pooledSession = false;
/* 2092 */     this.creationTime = new Date();
/* 2093 */     this.freedTime = new Date();
/* 2094 */     this.isIgnoreDeviceLicense = false; logger.finer("Enter", new Object[] { "<init>" }); UniJava.uniLog("Enter UniSession::UniSession()"); this.connection = new UniRPCConnection(); this.isActive = false; initDefaultValues(); UniJava.uniLog("Exit UniSession::UniSession()"); logger.finer("Exit", new Object[] { "<init>" }); } public Object clone() { logger.finer("Enter", new Object[] { "clone" }); try { Object object = super.clone(); logger.finer("Exit", new Object[] { "clone" }); return object; } catch (CloneNotSupportedException cloneNotSupportedException) { logger.warning("Fail to clonse session: {0}", new Object[] { cloneNotSupportedException, "clone" }); return null; }  } public UniSession(UniSession paramUniSession) throws UniSessionException { this.uniTransaction = null; this.uniCommand = null; this.uniNLSLocale = null; this.uniNLSMap = null; this.blockingStrategy = 2; this.lockStrategy = 0; this.releaseStrategy = 12; this.uniReturnCode = 0; this.numOpenFiles = 0; this.uniStatus = 0; this.uSSLD = null; this.sslMode = 0; this.MAC_ADDRESS = "JAVA"; this.DEVICE_NAME = "unknown host"; this.pooledSession = false; this.creationTime = new Date(); this.freedTime = new Date(); this.isIgnoreDeviceLicense = false; logger.finer("Enter", new Object[] { "<init>" }); UniJava.uniLog("Enter UniSession::UniSession( UniSession aSession )"); if (paramUniSession == null) { UniSessionException uniSessionException = new UniSessionException(39120); String str = "UniSession::UniSession( UniSession aSession ) " + uniSessionException.getMessage(); UniJava.uniLog(str); throw uniSessionException; }  if (paramUniSession.getSSLMode() == 1 || paramUniSession.getSSLMode() == 3) { UniSessionException uniSessionException = new UniSessionException(84444); String str = "UniSession::UniSession( UniSession aSession ) " + uniSessionException.getMessage(); UniJava.uniLog(str); throw uniSessionException; }  try { this.connection = new UniRPCConnection(paramUniSession.connection); } catch (UniRPCException uniRPCException) { UniJava.uniLog(uniRPCException.getMessage()); throw new UniSessionException(uniRPCException.getErrorCode()); }  this.isActive = false; initDefaultValues(); UniJava.uniLog("Exit UniSession::UniSession( UniSession aSession )"); logger.finer("Exit", new Object[] { "<init>" }); } public UniSession(int paramInt) throws UniSessionException { this.uniTransaction = null; this.uniCommand = null; this.uniNLSLocale = null; this.uniNLSMap = null; this.blockingStrategy = 2; this.lockStrategy = 0; this.releaseStrategy = 12; this.uniReturnCode = 0; this.numOpenFiles = 0; this.uniStatus = 0; this.uSSLD = null; this.sslMode = 0; this.MAC_ADDRESS = "JAVA"; this.DEVICE_NAME = "unknown host"; this.pooledSession = false; this.creationTime = new Date(); this.freedTime = new Date(); this.isIgnoreDeviceLicense = false; logger.finer("Enter: sslmode = {0}", new Object[] { Integer.valueOf(paramInt), "<init>" }); UniJava.uniLog("Enter UniSession::UniSession(int sslmode)"); if (paramInt != 0 && paramInt != 3 && paramInt != 1 && paramInt != 2) { UniSessionException uniSessionException = new UniSessionException(84446); String str = "UniSession::UniSession(int sslmode)" + uniSessionException.getMessage(); UniJava.uniLog(str); throw uniSessionException; }  this.connection = new UniRPCConnection(paramInt); initDefaultValues(); this.sslMode = paramInt; UniJava.uniLog("Exit UniSession::UniSession(int sslmode)"); logger.finer("Exit", new Object[] { "<init>" }); }
/*      */   protected synchronized void finalize() { logger.finer("Enter", new Object[] { "finalize" }); try { UniJava.uniLog("UniSession.finalize called"); UniJava.closeSessionInternal(this); } catch (UniSessionException uniSessionException) { logger.warning("Fail in finalization: {0}", new Object[] { uniSessionException, "finalize" }); uniSessionException.printStackTrace(); }
/*      */      logger.finer("Exit", new Object[] { "finalize" }); }
/*      */   public UniCommand command() throws UniSessionException { logger.finer("Enter", new Object[] { "command" }); UniJava.uniLog("Enter UniSession::command()"); checkEntryConditions(); if (this.uniCommand == null)
/*      */       try { this.uniCommand = new UniCommand(this); }
/*      */       catch (UniCommandException uniCommandException) { String str = uniCommandException.getMessage() + " Source: " + uniCommandException.getCause() + " Method: UniSession::command()"; UniJava.uniLog(str); throw new UniSessionException(uniCommandException.getErrorCode()); }
/* 2100 */         logger.finer("Exit", new Object[] { "comman" }); UniJava.uniLog("Exit UniSession::command()"); return this.uniCommand; } public String getLastServerError() throws UniSessionException { logger.finer("Enter", new Object[] { "getLastServerError" });
/* 2101 */     UniJava.uniLog("Enter UniSession::getLastServerError()");
/* 2102 */     if (!this.isActive) {
/* 2103 */       logger.finest("Exit: The session is not active, lastError = {0}", new Object[] { this.lastServerError, "getLastServerError" });
/* 2104 */       return this.lastServerError;
/*      */     } 
/*      */     
/* 2107 */     synchronized (this) {
/*      */       
/*      */       try {
/* 2110 */         this.outPacket.write(0, 85);
/* 2111 */         this.connection.call(this.outPacket, this.inPacket);
/*      */         
/* 2113 */         int i = this.inPacket.readInteger(0);
/*      */         
/* 2115 */         if (i == 0) {
/* 2116 */           String str1 = (new UniString(this, this.inPacket.readBytes(1))).toString();
/* 2117 */           logger.finest("Exit: error = {0}", new Object[] { str1, "getLastServerError" });
/* 2118 */           return str1;
/*      */         } 
/*      */ 
/*      */         
/* 2122 */         UniSessionException uniSessionException = new UniSessionException(i);
/* 2123 */         String str = uniSessionException.getMessage() + " Source: " + uniSessionException.getCause() + " Method: UniSession::getLastServerError()";
/* 2124 */         UniJava.uniLog(str);
/* 2125 */         throw uniSessionException;
/*      */       
/*      */       }
/* 2128 */       catch (UniRPCException uniRPCException) {
/*      */ 
/*      */         
/* 2131 */         UniJava.uniLog(uniRPCException.getMessage());
/* 2132 */         throw new UniSessionException(this.uniReturnCode);
/*      */       }
/*      */       finally {
/*      */         
/* 2136 */         UniJava.uniLog("Exit UniSession::getLastServerError()");
/*      */       } 
/*      */     }  }
/*      */ 
/*      */   
/*      */   private boolean isSessionAlive() {
/*      */     return this.connection.isServerAlive();
/*      */   }
/*      */   
/*      */   public UniCommand command(Object paramObject) throws UniSessionException {
/*      */     logger.finer("Enter: command = {0}", new Object[] { paramObject, "command" });
/*      */     this.uniCommand = command();
/*      */     this.uniCommand.setCommand(paramObject.toString());
/*      */     logger.finer("Exit", new Object[] { "command" });
/*      */     return this.uniCommand;
/*      */   }
/*      */   
/*      */   protected void connectInternal() throws UniSessionException {
/*      */     logger.finer("Enter", new Object[] { "connectInternal" });
/*      */     synchronized (this) {
/*      */       try {
/*      */         if (this.connection == null) {
/*      */           this.connection = new UniRPCConnection();
/*      */           this.isActive = false;
/*      */           initDefaultValues();
/*      */         } 
/*      */         if (this.proxyHost != null) {
/*      */           logger.finest("Proxy host is not null: proxyHost = {0} proxyPort = {1} proxySecurityToken = {2}", new Object[] { this.proxyHost, Integer.valueOf(this.proxyPort), this.proxySecurityToken, "connectInternal" });
/*      */           this.connection.setProxyHost(this.proxyHost);
/*      */           this.connection.setProxyPort(this.proxyPort);
/*      */           this.connection.setProxyToken(this.proxySecurityToken);
/*      */         } 
/*      */         this.connection.setHost(this.hostName);
/*      */         this.connection.setPort(this.hostPort);
/*      */         this.connection.setService(this.uniConnectionString);
/*      */         this.connection.setTimeoutSeconds(this.timeout);
/*      */         this.connection.setTransportType(this.transport);
/*      */         logger.finest("sslmode = {0}", new Object[] { Integer.valueOf(this.sslMode), "connectInternal" });
/*      */         if (this.sslMode == 0) {
/*      */           logger.finest("NON_SECURE_SESSION connect", new Object[] { "connectInternal" });
/*      */           try {
/*      */             this.connection.connect();
/*      */           } catch (UniException uniException) {
/*      */             if (this.uniConnectionString.equals("defcs")) {
/*      */               this.connection.setService("uvcs");
/*      */               this.connection.connect();
/*      */             } else {
/*      */               throw new UniSessionException(uniException.getErrorCode());
/*      */             } 
/*      */           } 
/*      */         } else if (this.sslMode == 1 || this.sslMode == 3) {
/*      */           logger.finest("SECURE_SESSION or SECURE_PROXY_SESSION connect", new Object[] { "connectInternal" });
/*      */           this.connection.sconnect(this.uSSLD);
/*      */         } else if (this.sslMode == 2) {
/*      */           logger.finest("EXTERNALLY_SECURE_PROXY_SESSION connect", new Object[] { "connectInternal" });
/*      */           if (this.proxyHost != null) {
/*      */             if (this.sslMode == 2) {
/*      */               logger.finest("connection.espconnect(uSSLD, false)", new Object[] { "connectInternal" });
/*      */               this.connection.espconnect(this.uSSLD, false);
/*      */             } else {
/*      */               logger.finest("connection.espconnect(uSSLD, true)", new Object[] { "connectInternal" });
/*      */               this.connection.espconnect(this.uSSLD, true);
/*      */             } 
/*      */           } else {
/*      */             throw new UniSessionException(84445);
/*      */           } 
/*      */         } else {
/*      */           throw new UniSessionException(84446);
/*      */         } 
/*      */         this.outPacket = new UniRPCPacket(this.connection);
/*      */         this.inPacket = new UniRPCPacket(this.connection);
/*      */         if (this.userName == null || this.userName.equals(""))
/*      */           throw new UniSessionException(80011); 
/*      */         if (this.accountPath == null || this.accountPath.equals(""))
/*      */           throw new UniSessionException(39125); 
/*      */         switch (getServerVersion()) {
/*      */           case 1:
/*      */             logger.finest("Old server version is used", new Object[] { "connectInternal" });
/*      */             this.outPacket.write(0, 3);
/*      */             this.outPacket.write(1, 4);
/*      */             this.outPacket.write(2, encode(this.userName));
/*      */             this.outPacket.write(3, encode(encrypt(this.password)));
/*      */             this.outPacket.write(4, encode(this.accountPath));
/*      */             this.outPacket.write(5, encode(this.licenseToken));
/*      */             this.outPacket.write(6, 0);
/*      */             break;
/*      */           default:
/*      */             logger.finest("New server version is used", new Object[] { "connectInternal" });
/*      */             this.outPacket.write(0, 4);
/*      */             this.outPacket.write(1, 6);
/*      */             this.outPacket.write(2, encode(this.userName));
/*      */             this.outPacket.write(3, encode(encrypt(this.password)));
/*      */             this.outPacket.write(4, encode(this.accountPath));
/*      */             this.outPacket.write(5, encode(this.licenseToken));
/*      */             this.outPacket.write(6, 0);
/*      */             if (this.isIgnoreDeviceLicense) {
/*      */               logger.finest("Ignore device license.", new Object[] { "connectInternal" });
/*      */               this.outPacket.write(7, "");
/*      */               this.outPacket.write(8, "");
/*      */               this.outPacket.write(9, getAltDeviceName());
/*      */               this.outPacket.write(10, "");
/*      */             } else {
/*      */               logger.finest("Apply device license.", new Object[] { "connectInternal" });
/*      */               this.outPacket.write(7, getIPaddress());
/*      */               this.outPacket.write(8, encode(getMacAddress()));
/*      */               this.outPacket.write(9, encode(getDeviceName()));
/*      */               this.outPacket.write(10, encode(getDeviceSubkey()));
/*      */             } 
/*      */             if (UniJava.getUOPooling()) {
/*      */               logger.finest("Pooling is enabled, begin to check if server supports pooling.", new Object[] { "connectInternal" });
/*      */               if (IsCPSupported(this.connection.getServerId())) {
/*      */                 this.outPacket.write(11, 1);
/*      */                 logger.finest("Server {0} support pooling", new Object[] { this.connection.getServerId(), "connectInternal" });
/*      */                 break;
/*      */               } 
/*      */               throw new UniSessionException(82002);
/*      */             } 
/*      */             this.outPacket.write(11, 0);
/*      */             break;
/*      */         } 
/*      */         this.connection.call(this.outPacket, this.inPacket);
/*      */         this.uniReturnCode = this.inPacket.readInteger(0);
/*      */         if (this.uniReturnCode == 0) {
/*      */           getHostInfo();
/*      */           nlsInit();
/*      */           this.isActive = true;
/*      */         } else {
/*      */           if (this.inPacket.getArgumentCount() > 1)
/*      */             this.lastServerError = this.inPacket.readString(1); 
/*      */           this.connection.close();
/*      */           throw new UniSessionException(this.uniReturnCode);
/*      */         } 
/*      */       } catch (UniRPCException uniRPCException) {
/*      */         throw new UniSessionException(uniRPCException.getErrorCode());
/*      */       } 
/*      */     } 
/*      */     logger.finer("Exit", new Object[] { "connectInternal" });
/*      */   }
/*      */   
/*      */   public void connect() throws UniSessionException {
/*      */     logger.finer("Enter", new Object[] { "connect" });
/*      */     logger.info("Begin to connect, parameters:\nhostname = {0}\nhostPort = {1}\nuserName = {2}\naccount\t= {3}\nconnection string = {4}\nsslmode = {5}", new Object[] { this.hostName, Integer.valueOf(this.hostPort), this.userName, this.accountPath, this.uniConnectionString, Integer.valueOf(this.sslMode), "connect" });
/*      */     if (!UniJava.getUOPooling() || this.proxyHost != null) {
/*      */       connectInternal();
/*      */     } else {
/*      */       if (UniJava.getUOPooling() == true && this.proxyHost != null)
/*      */         throw new UniSessionException(82005); 
/*      */       synchronized (this) {
/*      */         logger.info("Open pooled session.", new Object[] { "connect" });
/*      */         UniSession uniSession = UniJava.openPooledSession(this.hostName, this.hostPort, this.userName, this.password, this.accountPath, this.uniConnectionString, this.sslMode, this.timeout);
/*      */         this.connection = uniSession.connection;
/*      */         this.inPacket = uniSession.inPacket;
/*      */         this.outPacket = uniSession.outPacket;
/*      */         this.uniMarkCharacters = uniSession.uniMarkCharacters;
/*      */         this.uniMarkBytes = uniSession.uniMarkBytes;
/*      */         this.encoding = uniSession.encoding;
/*      */         this.charset = uniSession.charset;
/*      */         this.uniConnectionString = uniSession.uniConnectionString;
/*      */         this.uniDataSourceType = uniSession.uniDataSourceType;
/*      */         this.proxyHost = uniSession.proxyHost;
/*      */         this.proxySecurityToken = uniSession.proxySecurityToken;
/*      */         this.licenseToken = uniSession.licenseToken;
/*      */         this.uniSubKey = uniSession.uniSubKey;
/*      */         this.hostPort = uniSession.hostPort;
/*      */         this.proxyPort = uniSession.proxyPort;
/*      */         this.transport = uniSession.transport;
/*      */         this.compressionThreshold = uniSession.compressionThreshold;
/*      */         this.timeout = uniSession.timeout;
/*      */         this.encryptionType = uniSession.encryptionType;
/*      */         this.hostType = uniSession.hostType;
/*      */         this.isNLSEnabled = uniSession.isNLSEnabled;
/*      */         this.isNLSLocalesEnabled = uniSession.isNLSLocalesEnabled;
/*      */         this.isActive = uniSession.isActive;
/*      */         this.isNLSUnidataSession = uniSession.isNLSUnidataSession;
/*      */         this.uniNLSMap = uniSession.uniNLSMap;
/*      */         this.uniNLSLocale = uniSession.uniNLSLocale;
/*      */         this.sslMode = uniSession.sslMode;
/*      */         this.uniTransaction = uniSession.uniTransaction;
/*      */         this.uniCommand = uniSession.uniCommand;
/*      */         this.atVariableArray = uniSession.atVariableArray;
/*      */         this.blockingStrategy = uniSession.blockingStrategy;
/*      */         this.lockStrategy = uniSession.lockStrategy;
/*      */         this.releaseStrategy = uniSession.releaseStrategy;
/*      */         this.uniReturnCode = uniSession.uniReturnCode;
/*      */         this.numOpenFiles = uniSession.numOpenFiles;
/*      */         this.uniStatus = uniSession.uniStatus;
/*      */         this.uSSLD = uniSession.uSSLD;
/*      */         this.pooledSession = uniSession.pooledSession;
/*      */         this.creationTime = uniSession.creationTime;
/*      */         this.freedTime = uniSession.freedTime;
/*      */         uniSession.connection = null;
/*      */         uniSession.initDefaultValues();
/*      */         uniSession = null;
/*      */       } 
/*      */     } 
/*      */     logger.finer("Exit", new Object[] { "connect" });
/*      */   }
/*      */   
/*      */   public void connect(Object paramObject1, Object paramObject2, Object paramObject3, Object paramObject4) throws UniSessionException {
/*      */     logger.finer("Enter: aHost={0} aUser = {1} aPass={2}, aPath={3}", new Object[] { paramObject1, paramObject2, "******", paramObject4, "connect" });
/*      */     synchronized (this) {
/*      */       setHostName(paramObject1);
/*      */       setUserName(paramObject2);
/*      */       setPassword(paramObject3);
/*      */       setAccountPath(paramObject4);
/*      */       connect();
/*      */     } 
/*      */     logger.finer("Exit", new Object[] { "connect" });
/*      */   }
/*      */   
/*      */   public void connect(Object paramObject1, int paramInt, Object paramObject2, Object paramObject3, Object paramObject4) throws UniSessionException {
/*      */     logger.finer("Enter: aHost={0} aPortNumber = {1} aUser = {2} aPass=******, aPath={3}", new Object[] { paramObject1, Integer.valueOf(paramInt), paramObject2, paramObject4, "connect" });
/*      */     synchronized (this) {
/*      */       setHostPort(paramInt);
/*      */       connect(paramObject1, paramObject2, paramObject3, paramObject4);
/*      */     } 
/*      */     logger.finer("Exit", new Object[] { "connect" });
/*      */   }
/*      */   
/*      */   public void connect(Object paramObject1, Object paramObject2, Object paramObject3, Object paramObject4, Object paramObject5, Object paramObject6) throws UniSessionException {
/*      */     logger.finer("Enter: aHost={0} aUser = {1} aPass={2}, aPath={3}, aProxyHost = {4}, aProxyToken = {5}", new Object[] { paramObject1, paramObject2, "******", paramObject4, paramObject5, paramObject6, "connect" });
/*      */     synchronized (this) {
/*      */       setProxyHost(paramObject5);
/*      */       setProxyToken(paramObject6);
/*      */       connect(paramObject1, paramObject2, paramObject3, paramObject4);
/*      */     } 
/*      */     logger.finer("Exit", new Object[] { "connect" });
/*      */   }
/*      */   
/*      */   public void connect(Object paramObject1, Object paramObject2, Object paramObject3, Object paramObject4, Object paramObject5, int paramInt, Object paramObject6) throws UniSessionException {
/*      */     logger.finer("Enter: aHost={0} aUser = {1} aPass={2}, aPath={3}, aProxyHost = {4}, aProxyPort = {5}, aProxyToken = {6}", new Object[] { paramObject1, paramObject2, "******", paramObject4, paramObject5, Integer.valueOf(paramInt), paramObject6, "connect" });
/*      */     synchronized (this) {
/*      */       setProxyPort(paramInt);
/*      */       connect(paramObject1, paramObject2, paramObject3, paramObject4, paramObject5, paramObject6);
/*      */     } 
/*      */     logger.finer("Exit", new Object[] { "connect" });
/*      */   }
/*      */   
/*      */   public void connect(Object paramObject1, int paramInt, Object paramObject2, Object paramObject3, Object paramObject4, Object paramObject5, Object paramObject6) throws UniSessionException {
/*      */     logger.finer("Enter: aHost={0}  aHostPort = {1} aUser = {2} aPass={3}, aPath={4}, aProxyHost = {5},  aProxyToken = {6}", new Object[] { paramObject1, Integer.valueOf(paramInt), paramObject2, "******", paramObject4, paramObject5, paramObject6, "connect" });
/*      */     synchronized (this) {
/*      */       setHostPort(paramInt);
/*      */       connect(paramObject1, paramObject2, paramObject3, paramObject4, paramObject5, paramObject6);
/*      */     } 
/*      */     logger.finer("Exit", new Object[] { "connect" });
/*      */   }
/*      */   
/*      */   public void disconnect() throws UniSessionException {
/*      */     logger.finer("Enter", new Object[] { "disconnect" });
/*      */     synchronized (this) {
/*      */       UniJava.uniLog("Enter UniSession::disconnect()");
/*      */       UniJava.closeSessionInternal(this);
/*      */       UniJava.uniLog("Exit UniSession::disconnect()");
/*      */     } 
/*      */     logger.finer("Exit", new Object[] { "disconnect" });
/*      */   }
/*      */   
/*      */   protected void disconnectServer() throws UniSessionException {
/*      */     logger.finer("Enter", new Object[] { "disconnectServer" });
/*      */     if (!this.isActive) {
/*      */       logger.finest("Exit: isActive is false, do nothing.", new Object[] { "disconnectServer" });
/*      */       return;
/*      */     } 
/*      */     synchronized (this) {
/*      */       try {
/*      */         this.connection.close();
/*      */       } catch (UniRPCException uniRPCException) {
/*      */         throw new UniSessionException(uniRPCException.getErrorCode());
/*      */       } finally {
/*      */         initDefaultValues();
/*      */         this.connection = null;
/*      */       } 
/*      */     } 
/*      */     logger.finer("Exit", new Object[] { "disconnectServer" });
/*      */   }
/*      */   
/*      */   public UniDataSet dataSet() {
/*      */     logger.finer("Enter", new Object[] { "dataSet" });
/*      */     UniJava.uniLog("Enter UniSession::dataSet()");
/*      */     UniDataSet uniDataSet = new UniDataSet(this);
/*      */     UniJava.uniLog("Exit UniSession::dataSet()");
/*      */     logger.finer("Exit", new Object[] { "dataSet" });
/*      */     return uniDataSet;
/*      */   }
/*      */   
/*      */   public UniDynArray dynArray() {
/*      */     logger.finer("Enter", new Object[] { "dynArray" });
/*      */     UniJava.uniLog("Enter UniSession::dynArray()");
/*      */     UniDynArray uniDynArray = new UniDynArray(this);
/*      */     UniJava.uniLog("Exit UniSession::dynArray()");
/*      */     logger.finer("Exit", new Object[] { "dynArray" });
/*      */     return uniDynArray;
/*      */   }
/*      */   
/*      */   public UniDynArray dynArray(Object paramObject) {
/*      */     logger.finer("Enter", new Object[] { "dynArray" });
/*      */     UniJava.uniLog("Enter UniSession::dynArray( Object aString )");
/*      */     UniDynArray uniDynArray = new UniDynArray(this, paramObject);
/*      */     UniJava.uniLog("Exit UniSession::dynArray( Object aString )");
/*      */     logger.finer("Exit", new Object[] { "dynArray" });
/*      */     return uniDynArray;
/*      */   }
/*      */   
/*      */   public String getAtVariable(int paramInt) throws UniSessionException {
/*      */     logger.finer("Enter: aTokenVal = {0}", new Object[] { Integer.valueOf(paramInt), "getAtVariable" });
/*      */     UniJava.uniLog("Enter UniSession::getAtVariable( int aTokenVal )");
/*      */     String str = getValue(paramInt);
/*      */     UniJava.uniLog("Exit UniSession::getAtVariable( int aTokenVal )");
/*      */     logger.finer("Exit: Get value = {0}", new Object[] { str, "getAtVariable" });
/*      */     return str;
/*      */   }
/*      */   
/*      */   public int getDefaultBlockingStrategy() {
/*      */     logger.finer("Enter", new Object[] { "getDefaultBlockingStrategy" });
/*      */     logger.finer("Exit: blockingStrategy = {0}", new Object[] { Integer.valueOf(this.blockingStrategy), "getDefaultBlockingStrategy" });
/*      */     return this.blockingStrategy;
/*      */   }
/*      */   
/*      */   public int getDefaultLockStrategy() {
/*      */     logger.finer("Enter", new Object[] { "getDefaultLockStrategy" });
/*      */     logger.finer("Exit: lockStrategy = {0}", new Object[] { Integer.valueOf(this.lockStrategy), "getDefaultLockStrategy" });
/*      */     return this.lockStrategy;
/*      */   }
/*      */   
/*      */   public int getDefaultReleaseStrategy() {
/*      */     logger.finer("Enter", new Object[] { "getDefaultReleaseStrategy" });
/*      */     logger.finer("Exit: releaseStrategy = {0}", new Object[] { Integer.valueOf(this.releaseStrategy), "getDefaultReleaseStrategy" });
/*      */     return this.releaseStrategy;
/*      */   }
/*      */   
/*      */   public int getMaxOpenFiles() {
/*      */     logger.finer("Enter", new Object[] { "getMaxOpenFiles" });
/*      */     logger.finer("Exit: MAX_OPEN_FILES = {0}", new Object[] { Integer.valueOf(32), "getMaxOpenFiles" });
/*      */     return 32;
/*      */   }
/*      */   
/*      */   public int getNumOpenFiles() {
/*      */     logger.finer("Enter", new Object[] { "getNumOpenFiles" });
/*      */     logger.finer("Exit: numOpenFiles = {0}", new Object[] { Integer.valueOf(this.numOpenFiles), "getNumOpenFiles" });
/*      */     return this.numOpenFiles;
/*      */   }
/*      */   
/*      */   public UniSSLDescriptor getSSLDescriptor() {
/*      */     logger.finer("Enter", new Object[] { "getSSLDescriptor" });
/*      */     logger.finer("Exit: uSSLD = {0}", new Object[] { this.uSSLD, "getSSLDescriptor" });
/*      */     return this.uSSLD;
/*      */   }
/*      */   
/*      */   public UniString iconv(Object paramObject1, Object paramObject2) throws UniStringException {
/*      */     logger.finer("Enter: aString = {0}, aConvCode = {1}", new Object[] { paramObject1, paramObject2, "iconv" });
/*      */     UniJava.uniLog("Enter UniSession::iconv( Object aString, Object aConvCode )");
/*      */     synchronized (this) {
/*      */       UniString uniString1 = new UniString(this, paramObject1);
/*      */       UniString uniString2 = uniString1.iconv(this, paramObject2);
/*      */       UniJava.uniLog("UniSession::iconv() Converted String is " + uniString2);
/*      */       this.uniStatus = uniString1.status();
/*      */       logger.finer("Exit: converted string = {0} string status = {1}", new Object[] { uniString2, Integer.valueOf(this.uniStatus), "iconv" });
/*      */       UniJava.uniLog("Exit UniSession::iconv( Object aString, Object aConvCode )");
/*      */       return uniString2;
/*      */     } 
/*      */   }
/*      */   
/*      */   public boolean isnSecure() {
/*      */     logger.finer("Enter", new Object[] { "isnSecure" });
/*      */     if (this.sslMode == 0) {
/*      */       logger.finer("Exit: returns ture", new Object[] { "isnSecure" });
/*      */       return true;
/*      */     } 
/*      */     logger.finer("Exit: returns false", new Object[] { "isnSecure" });
/*      */     return false;
/*      */   }
/*      */   
/*      */   public int getSSLMode() {
/*      */     logger.finer("Enter", new Object[] { "getSSLMode" });
/*      */     logger.finer("Exit: sslMode = {0}", new Object[] { Integer.valueOf(this.sslMode), "getSSLMode" });
/*      */     return this.sslMode;
/*      */   }
/*      */   
/*      */   public UniNLSlocale nlsLocale() throws UniSessionException {
/*      */     logger.finer("Enter", new Object[] { "nlsLocale" });
/*      */     UniJava.uniLog("Enter UniSession::nlsLocale()");
/*      */     checkEntryConditions();
/*      */     if (this.isNLSEnabled && !this.isNLSUnidataSession)
/*      */       if (this.uniNLSLocale == null)
/*      */         this.uniNLSLocale = new UniNLSlocale(this);  
/*      */     logger.finer("Exit: nlsLocale = {0}", new Object[] { this.uniNLSLocale, "nlsLocale" });
/*      */     UniJava.uniLog("Exit UniSession::nlsLocale()");
/*      */     return this.uniNLSLocale;
/*      */   }
/*      */   
/*      */   public UniNLSmap nlsMap() throws UniSessionException {
/*      */     logger.finer("Enter", new Object[] { "nlsMap" });
/*      */     UniJava.uniLog("Enter UniSession::nlsMap()");
/*      */     checkEntryConditions();
/*      */     if (this.isNLSEnabled && !this.isNLSUnidataSession)
/*      */       if (this.uniNLSMap == null)
/*      */         this.uniNLSMap = new UniNLSmap(this);  
/*      */     logger.finer("Exit: nlsMap = {0}", new Object[] { this.uniNLSMap, "nlsMap" });
/*      */     UniJava.uniLog("Exit UniSession::nlsMap()");
/*      */     return this.uniNLSMap;
/*      */   }
/*      */   
/*      */   public UniString oconv(Object paramObject1, Object paramObject2) throws UniStringException {
/*      */     logger.finer("Enter: aString = {0}, aConvCode = {1}", new Object[] { paramObject1, paramObject2, "oconv" });
/*      */     UniJava.uniLog("Enter UniSession::oconv( Object aString, Object aConvCode )");
/*      */     synchronized (this) {
/*      */       UniString uniString1 = new UniString(this, paramObject1);
/*      */       UniString uniString2 = uniString1.oconv(this, paramObject2);
/*      */       this.uniStatus = uniString1.status();
/*      */       logger.finer("Exit: converted string = {0}, string status={1}", new Object[] { uniString2, Integer.valueOf(this.uniStatus), "oconv" });
/*      */       UniJava.uniLog("Exit UniSession::oconv( Object aString, Object aConvCode )");
/*      */       return uniString2;
/*      */     } 
/*      */   }
/*      */   
/*      */   public UniFile openFile(Object paramObject) throws UniSessionException {
/*      */     logger.finer("Enter: aFileName = {0}", new Object[] { paramObject, "openFile" });
/*      */     UniJava.uniLog("Enter UniSession::openFile()");
/*      */     checkEntryConditions();
/*      */     try {
/*      */       UniFile uniFile = new UniFile(this, paramObject, 0);
/*      */       UniJava.uniLog("Exit UniSession::openFile()");
/*      */       logger.finer("Exit", new Object[] { "openFile" });
/*      */       return uniFile;
/*      */     } catch (UniFileException uniFileException) {
/*      */       String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniSession::openFile()";
/*      */       UniJava.uniLog(str);
/*      */       throw new UniSessionException(uniFileException.getErrorCode());
/*      */     } 
/*      */   }
/*      */   
/*      */   public UniFile open(Object paramObject) throws UniSessionException {
/*      */     logger.finer("Enter: aFileName = {0}", new Object[] { paramObject, "open" });
/*      */     UniFile uniFile = openFile(paramObject);
/*      */     logger.finer("Exit", new Object[] { "open" });
/*      */     return uniFile;
/*      */   }
/*      */   
/*      */   public UniDictionary openDict(Object paramObject) throws UniSessionException {
/*      */     logger.finer("Enter: aFileName = {0}", new Object[] { paramObject, "openDict" });
/*      */     UniJava.uniLog("Enter UniSession::openDict()");
/*      */     checkEntryConditions();
/*      */     try {
/*      */       UniDictionary uniDictionary = new UniDictionary(this, paramObject, 1);
/*      */       UniJava.uniLog("Exit UniSession::openDict()");
/*      */       logger.finer("Exit", new Object[] { "openDict" });
/*      */       return uniDictionary;
/*      */     } catch (UniFileException uniFileException) {
/*      */       String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniSession::openDict()";
/*      */       UniJava.uniLog(str);
/*      */       throw new UniSessionException(uniFileException.getErrorCode());
/*      */     } 
/*      */   }
/*      */   
/*      */   public UniSequentialFile openSeq(Object paramObject1, Object paramObject2, boolean paramBoolean) throws UniSessionException {
/*      */     logger.finer("Enter: aFileName = {0}, aRecordID = {1}, aCreateFlag = {2}", new Object[] { paramObject1, paramObject2, Boolean.valueOf(paramBoolean), "openSeq" });
/*      */     UniJava.uniLog("Enter UniSession::openSeq()");
/*      */     checkEntryConditions();
/*      */     try {
/*      */       UniSequentialFile uniSequentialFile = new UniSequentialFile(this, paramObject1, paramObject2, paramBoolean);
/*      */       UniJava.uniLog("Exit UniSession::openSeq()");
/*      */       logger.finer("Exit", new Object[] { "openSeq" });
/*      */       return uniSequentialFile;
/*      */     } catch (UniSequentialFileException uniSequentialFileException) {
/*      */       String str = uniSequentialFileException.getMessage() + " Source: " + uniSequentialFileException.getCause() + " Method: UniSession::openSeq()";
/*      */       UniJava.uniLog(str);
/*      */       throw new UniSessionException(uniSequentialFileException.getErrorCode());
/*      */     } 
/*      */   }
/*      */   
/*      */   public void releaseTaskLock(int paramInt) throws UniSessionException {
/*      */     logger.finer("Enter aLockNum = {0}", new Object[] { Integer.valueOf(paramInt), "releaseTaskLock" });
/*      */     UniJava.uniLog("Enter UniSession::releaseTaskLock( int aLockNum )");
/*      */     synchronized (this) {
/*      */       checkEntryConditions();
/*      */       if (paramInt < 0 || paramInt > 64) {
/*      */         UniSessionException uniSessionException = new UniSessionException(30098);
/*      */         String str = uniSessionException.getMessage() + " Source: " + uniSessionException.getCause() + " Method: UniSession::releaseTaskLock( int aLockNum )";
/*      */         UniJava.uniLog(str);
/*      */         throw uniSessionException;
/*      */       } 
/*      */       try {
/*      */         this.outPacket.write(0, 59);
/*      */         this.outPacket.write(1, paramInt);
/*      */         this.connection.call(this.outPacket, this.inPacket);
/*      */         this.uniReturnCode = this.inPacket.readInteger(0);
/*      */       } catch (UniRPCException uniRPCException) {
/*      */         String str = uniRPCException.getMessage() + " Source: " + uniRPCException.getCause() + " Method: UniSession::releaseTaskLock( int aLockNum )";
/*      */         UniJava.uniLog(str);
/*      */         throw new UniSessionException(uniRPCException.getErrorCode());
/*      */       } 
/*      */     } 
/*      */     logger.finer("Exit", new Object[] { "releaseTaskLock" });
/*      */     UniJava.uniLog("Exit UniSession::releaseTaskLock( int aLockNum )");
/*      */   }
/*      */   
/*      */   public UniSelectList selectList(int paramInt) throws UniSessionException {
/*      */     logger.finer("Enter: aSelectListNumber = {0}", new Object[] { Integer.valueOf(paramInt), "selectList" });
/*      */     UniJava.uniLog("Enter UniSession::selectList()");
/*      */     checkEntryConditions();
/*      */     try {
/*      */       UniSelectList uniSelectList = new UniSelectList(this, paramInt);
/*      */       logger.finer("Exit", new Object[] { "selectList" });
/*      */       UniJava.uniLog("Exit UniSession::selectList()");
/*      */       return uniSelectList;
/*      */     } catch (UniSelectListException uniSelectListException) {
/*      */       String str = uniSelectListException.getMessage() + " Source: " + uniSelectListException.getCause() + " Method: UniSession::selectList()";
/*      */       UniJava.uniLog(str);
/*      */       throw new UniSessionException(uniSelectListException.getErrorCode());
/*      */     } 
/*      */   }
/*      */   
/*      */   public void setAtVariable(int paramInt, Object paramObject) throws UniSessionException {
/*      */     logger.finer("Enter: aTokenVal = {0}, aAtVariable = {1}", new Object[] { Integer.valueOf(paramInt), paramObject, "setAtVariable" });
/*      */     UniJava.uniLog("Enter UniSession::setAtVariable( int aTokenVal, Object aAtVariable )");
/*      */     if (paramInt == 7 || paramInt == 11)
/*      */       setValue(paramInt, paramObject.toString()); 
/*      */     UniJava.uniLog("Exit UniSession::setAtVariable( int aTokenVal, Object aAtVariable )");
/*      */     logger.finer("Exit", new Object[] { "setAtVariable" });
/*      */   }
/*      */   
/*      */   public void setCompressionThreshold(int paramInt) throws UniSessionException {
/*      */     logger.finer("Enter: aCompressionThresholdVal = {0}", new Object[] { Integer.valueOf(paramInt), "setCompressionThreshold" });
/*      */     try {
/*      */       setCompressionThresholdInt(paramInt);
/*      */     } catch (UniConnectionException uniConnectionException) {
/*      */       UniSessionException uniSessionException = new UniSessionException(uniConnectionException.getErrorCode());
/*      */       String str = uniSessionException.getMessage() + " Source: " + uniSessionException.getCause() + " Property: UniSession::compressionThreshold";
/*      */       UniJava.uniLog(str);
/*      */       throw uniSessionException;
/*      */     } 
/*      */     logger.finer("Exit", new Object[] { "setCompressionThreshold" });
/*      */   }
/*      */   
/*      */   public void setDefaultBlockingStrategy(int paramInt) throws UniSessionException {
/*      */     logger.finer("Enter: aBlockingStrategy = {0}", new Object[] { Integer.valueOf(paramInt), "setDefaultBlockingStrategy" });
/*      */     if (paramInt < 1 || paramInt > 2) {
/*      */       UniSessionException uniSessionException = new UniSessionException("UniSession.setDefaultBlockingStrategy() failed:  Strategy eitherWAIT_ON_LOCKED (1) or RETURN_ON_LOCKED(2)", 14022);
/*      */       String str = uniSessionException.getMessage() + " Source: " + uniSessionException.getCause() + " Property: int blockingStrategy";
/*      */       UniJava.uniLog(str);
/*      */       throw uniSessionException;
/*      */     } 
/*      */     this.blockingStrategy = paramInt;
/*      */     logger.finer("Exit", new Object[] { "setDefaultBlockingStrategy" });
/*      */   }
/*      */   
/*      */   public void setDefaultEncryptionType(int paramInt) throws UniSessionException {
/*      */     logger.finer("Enter: aEncryptionType = {0}", new Object[] { Integer.valueOf(paramInt), "setDefaultEncryptionType" });
/*      */     try {
/*      */       setDefaultEncryptionTypeInt(paramInt);
/*      */     } catch (UniConnectionException uniConnectionException) {
/*      */       throw new UniSessionException(uniConnectionException.getErrorCode());
/*      */     } 
/*      */     logger.finer("Exit", new Object[] { "setDefaultEncryptionType" });
/*      */   }
/*      */   
/*      */   public void setDefaultLockStrategy(int paramInt) throws UniSessionException {
/*      */     logger.finer("Enter: aLockingStrategy = {0}", new Object[] { Integer.valueOf(paramInt), "setDefaultLockStrategy" });
/*      */     if (paramInt < 0 || paramInt > 2) {
/*      */       UniSessionException uniSessionException = new UniSessionException("UniSession.setDefaultLockStrategy() failed:  Strategy eitherNO_LOCKS (0), EXCLUSIVE_UPDATE (1) or SHARED_READ(2)", 14022);
/*      */       String str = uniSessionException.getMessage() + " Source: " + uniSessionException.getCause() + " Method: UniSession::setDefaultLockStrategy( int aLockingStrategy )";
/*      */       UniJava.uniLog(str);
/*      */       throw uniSessionException;
/*      */     } 
/*      */     this.lockStrategy = paramInt;
/*      */     logger.finer("Exit", new Object[] { "setDefaultLockStrategy" });
/*      */   }
/*      */   
/*      */   public void setDefaultReleaseStrategy(int paramInt) throws UniSessionException {
/*      */     logger.finer("Enter: aReleaseStrategy = {0}", new Object[] { Integer.valueOf(paramInt), "setDefaultReleaseStrategy" });
/*      */     if (paramInt < 0 || paramInt > 8) {
/*      */       UniSessionException uniSessionException = new UniSessionException("UniSession.setDefaultReleaseStrategy() failed:  Strategy eitherWRITE_RELEASE (1), READ_RELEASE (2), EXPLICIT_RELEASE (4) or CHANGE_RELEASE (8)", 14022);
/*      */       String str = uniSessionException.getMessage() + " Source: " + uniSessionException.getCause() + " Property: int releaseStrategy";
/*      */       UniJava.uniLog(str);
/*      */       throw uniSessionException;
/*      */     } 
/*      */     this.releaseStrategy = paramInt;
/*      */     logger.finer("Exit", new Object[] { "setDefaultReleaseStrategy" });
/*      */   }
/*      */   
/*      */   public void setSSLDescriptor(UniSSLDescriptor paramUniSSLDescriptor) {
/*      */     logger.finer("Enter: ussld = {0}", new Object[] { paramUniSSLDescriptor, "setSSLDescriptor" });
/*      */     this.uSSLD = paramUniSSLDescriptor;
/*      */     logger.finer("Exit", new Object[] { "setSSLDescriptor" });
/*      */   }
/*      */   
/*      */   public void setTaskLock(int paramInt) throws UniSessionException {
/*      */     logger.finer("Enter: aLockNum = {0}", new Object[] { Integer.valueOf(paramInt), "setTaskLock" });
/*      */     UniJava.uniLog("Enter UniSession::setTaskLock()");
/*      */     synchronized (this) {
/*      */       checkEntryConditions();
/*      */       if (paramInt < 0 || paramInt > 64) {
/*      */         UniSessionException uniSessionException = new UniSessionException(30098);
/*      */         String str = uniSessionException.getMessage() + " Source: " + uniSessionException.getCause() + " Method: UniSession::setTaskLock()";
/*      */         UniJava.uniLog(str);
/*      */         throw uniSessionException;
/*      */       } 
/*      */       try {
/*      */         this.outPacket.write(0, 31);
/*      */         this.outPacket.write(1, paramInt);
/*      */         this.connection.call(this.outPacket, this.inPacket);
/*      */         this.uniReturnCode = this.inPacket.readInteger(0);
/*      */         if (this.uniReturnCode != 0) {
/*      */           UniSessionException uniSessionException = new UniSessionException(30002);
/*      */           String str = uniSessionException.getMessage() + " Source: " + uniSessionException.getCause() + " Method: UniSession::setTaskLock()";
/*      */           UniJava.uniLog(str);
/*      */           throw uniSessionException;
/*      */         } 
/*      */       } catch (UniRPCException uniRPCException) {
/*      */         UniSessionException uniSessionException = new UniSessionException(uniRPCException.getErrorCode());
/*      */         String str = uniSessionException.getMessage() + " Source: " + uniSessionException.getCause() + " Method: UniSession::setTaskLock()";
/*      */         UniJava.uniLog(str);
/*      */         throw uniSessionException;
/*      */       } 
/*      */     } 
/*      */     logger.finer("Exit", new Object[] { "setTaskLock" });
/*      */     UniJava.uniLog("Exit UniSession::setTaskLock()");
/*      */   }
/*      */   
/*      */   public void setTimeout(int paramInt) throws UniSessionException {
/*      */     logger.finer("Enter: aTimeoutVal = {0}", new Object[] { Integer.valueOf(paramInt), "setTimeout" });
/*      */     try {
/*      */       setTimeoutInt(paramInt);
/*      */     } catch (UniConnectionException uniConnectionException) {
/*      */       UniJava.uniLog(uniConnectionException.getExtendedMessage());
/*      */       throw new UniSessionException(uniConnectionException.getErrorCode());
/*      */     } 
/*      */     logger.finer("Exit", new Object[] { "setTimeout" });
/*      */   }
/*      */   
/*      */   protected void setMarks(String[] paramArrayOfString) {
/*      */     logger.finer("Enter: MarksArray = {0}", new Object[] { String.join(" ", (CharSequence[])paramArrayOfString), "setMarks" });
/*      */     this.uniMarkCharacters = paramArrayOfString;
/*      */     UniTokens.AT_IM = this.uniMarkCharacters[0];
/*      */     UniTokens.AT_FM = this.uniMarkCharacters[1];
/*      */     UniTokens.AT_VM = this.uniMarkCharacters[2];
/*      */     UniTokens.AT_SVM = this.uniMarkCharacters[3];
/*      */     UniTokens.AT_TM = this.uniMarkCharacters[4];
/*      */     UniTokens.AT_SQLNULL = this.uniMarkCharacters[5];
/*      */     UniTokens.defaultMarkArray[0] = UniTokens.AT_IM;
/*      */     UniTokens.defaultMarkArray[1] = UniTokens.AT_FM;
/*      */     UniTokens.defaultMarkArray[2] = UniTokens.AT_VM;
/*      */     UniTokens.defaultMarkArray[3] = UniTokens.AT_SVM;
/*      */     UniTokens.defaultMarkArray[4] = UniTokens.AT_TM;
/*      */     UniTokens.defaultMarkArray[5] = UniTokens.AT_SQLNULL;
/*      */     UniTokens.IM_CHAR = Character.valueOf(UniTokens.AT_IM.charAt(0));
/*      */     UniTokens.FM_CHAR = Character.valueOf(UniTokens.AT_FM.charAt(0));
/*      */     UniTokens.VM_CHAR = Character.valueOf(UniTokens.AT_VM.charAt(0));
/*      */     UniTokens.SVM_CHAR = Character.valueOf(UniTokens.AT_SVM.charAt(0));
/*      */     UniTokens.TM_CHAR = Character.valueOf(UniTokens.AT_TM.charAt(0));
/*      */     UniTokens.SQLNULL_CHAR = Character.valueOf(UniTokens.AT_SQLNULL.charAt(0));
/*      */     logger.finer("Exit", new Object[] { "setMarks" });
/*      */   }
/*      */   
/*      */   public int status() {
/*      */     logger.finer("Enter", new Object[] { "status" });
/*      */     logger.finer("Exit: status = {0}", new Object[] { Integer.valueOf(this.uniStatus), "status" });
/*      */     return this.uniStatus;
/*      */   }
/*      */   
/*      */   public UniSubroutine subroutine(Object paramObject, int paramInt) throws UniSessionException {
/*      */     logger.finer("Enter: aSubName = {0}, aNumArgs = {1}", new Object[] { paramObject, Integer.valueOf(paramInt), "subroutine" });
/*      */     UniJava.uniLog("Enter UniSession::subroutine()");
/*      */     checkEntryConditions();
/*      */     try {
/*      */       UniSubroutine uniSubroutine = new UniSubroutine(this, paramObject, paramInt);
/*      */       logger.finer("Exit", new Object[] { "subroutine" });
/*      */       UniJava.uniLog("Exit UniSession::subroutine()");
/*      */       return uniSubroutine;
/*      */     } catch (UniSubroutineException uniSubroutineException) {
/*      */       String str = uniSubroutineException.getMessage() + " Source: " + uniSubroutineException.getCause() + " Method: UniSession::subroutine()";
/*      */       UniJava.uniLog(str);
/*      */       throw new UniSessionException(uniSubroutineException.getErrorCode());
/*      */     } 
/*      */   }
/*      */   
/*      */   public UniXML xml() throws UniSessionException {
/*      */     logger.finer("Enter", new Object[] { "xml" });
/*      */     checkEntryConditions();
/*      */     try {
/*      */       UniXML uniXML = new UniXML(this);
/*      */       logger.finer("Exit", new Object[] { "xml" });
/*      */       return uniXML;
/*      */     } catch (UniXMLException uniXMLException) {
/*      */       throw new UniSessionException(uniXMLException.getErrorCode());
/*      */     } 
/*      */   }
/*      */   
/*      */   public UniTransaction transaction() throws UniSessionException {
/*      */     logger.finer("Enter", new Object[] { "transaction" });
/*      */     UniJava.uniLog("Enter UniSession::transaction()");
/*      */     checkEntryConditions();
/*      */     if (this.uniTransaction == null)
/*      */       try {
/*      */         this.uniTransaction = new UniTransaction(this);
/*      */       } catch (UniTransactionException uniTransactionException) {
/*      */         String str = uniTransactionException.getMessage() + " Source: " + uniTransactionException.getCause() + " Method: UniSession::transaction()";
/*      */         UniJava.uniLog(str);
/*      */         throw new UniSessionException(uniTransactionException.getErrorCode());
/*      */       }  
/*      */     logger.finer("Exit", new Object[] { "transaction" });
/*      */     UniJava.uniLog("Exit UniSession::transaction()");
/*      */     return this.uniTransaction;
/*      */   }
/*      */   
/*      */   protected String getValue(int paramInt) throws UniSessionException {
/*      */     logger.finer("Enter: key = {0}", new Object[] { Integer.valueOf(paramInt), "getValue" });
/*      */     UniJava.uniLog("Enter UniSession::getValue( int key )");
/*      */     String str = null;
/*      */     synchronized (this) {
/*      */       try {
/*      */         this.outPacket.write(0, 25);
/*      */         this.outPacket.write(1, paramInt);
/*      */         this.connection.call(this.outPacket, this.inPacket);
/*      */         int i = this.inPacket.readInteger(0);
/*      */         if (i == 0) {
/*      */           str = decode(this.inPacket.readBytes(1));
/*      */         } else {
/*      */           throw new UniSessionException(i);
/*      */         } 
/*      */       } catch (UniRPCException uniRPCException) {
/*      */         UniJava.uniLog(uniRPCException.getMessage());
/*      */         throw new UniSessionException(uniRPCException.getErrorCode());
/*      */       } finally {
/*      */         UniJava.uniLog("Exit UniSession::getValue( int key )");
/*      */         logger.finer("Exit", new Object[] { "getValue" });
/*      */       } 
/*      */     } 
/*      */     return str;
/*      */   }
/*      */   
/*      */   protected boolean isCommandActive() {
/*      */     logger.finer("Enter", new Object[] { "isCommandActive" });
/*      */     if (this.uniCommand != null) {
/*      */       int i = this.uniCommand.status();
/*      */       if (i == 1 || i == 2) {
/*      */         logger.finer("Exit: command is active.", new Object[] { "isCommandActive" });
/*      */         return true;
/*      */       } 
/*      */     } 
/*      */     logger.finer("Exit: command is inactive.", new Object[] { "isCommandActive" });
/*      */     return false;
/*      */   }
/*      */   
/*      */   private void checkEntryConditions() throws UniSessionException {
/*      */     if (!isActive()) {
/*      */       UniSessionException uniSessionException = new UniSessionException(39120);
/*      */       String str = uniSessionException.getMessage() + " Source: " + uniSessionException.getCause() + " Method: UniNLSMap::checkEntryConditions()";
/*      */       UniJava.uniLog(str);
/*      */       throw uniSessionException;
/*      */     } 
/*      */     if (isCommandActive()) {
/*      */       UniSessionException uniSessionException = new UniSessionException(30114);
/*      */       String str = uniSessionException.getMessage() + " Source: " + uniSessionException.getCause() + " Method: UniNLSMap::checkEntryConditions()";
/*      */       UniJava.uniLog(str);
/*      */       throw uniSessionException;
/*      */     } 
/*      */   }
/*      */   
/*      */   private void getHostInfo() throws UniRPCException {
/*      */     logger.finer("Enter", new Object[] { "getHostInfo" });
/*      */     synchronized (this) {
/*      */       this.outPacket.write(0, 69);
/*      */       this.connection.call(this.outPacket, this.inPacket);
/*      */       int i = this.inPacket.readInteger(0);
/*      */       if (i == 0) {
/*      */         this.userName = decode(this.inPacket.readBytes(1));
/*      */         this.hostType = this.inPacket.readInteger(2);
/*      */         logger.finest("Get userName = {0}, hostType = {1}", new Object[] { this.userName, Integer.valueOf(this.hostType), "getHostInfo" });
/*      */       } 
/*      */     } 
/*      */     logger.finer("Exit", new Object[] { "getHostInfo" });
/*      */   }
/*      */   
/*      */   private int getIPaddress() {
/*      */     try {
/*      */       return InetAddress.getLocalHost().hashCode();
/*      */     } catch (UnknownHostException unknownHostException) {
/*      */       return 0;
/*      */     } 
/*      */   }
/*      */   
/*      */   private String getMacAddress() {
/*      */     return "JAVA";
/*      */   }
/*      */   
/*      */   private String getDeviceName() {
/*      */     try {
/*      */       return InetAddress.getLocalHost().getHostName();
/*      */     } catch (UnknownHostException unknownHostException) {
/*      */       return "unknown host";
/*      */     } 
/*      */   }
/*      */   
/*      */   private void nlsInit() {
/*      */     logger.finer("Enter", new Object[] { "nlsInit" });
/*      */     UniJava.uniLog("Enter UniSession::nlsInit()");
/*      */     this.isNLSEnabled = false;
/*      */     this.isNLSLocalesEnabled = false;
/*      */     this.isNLSUnidataSession = false;
/*      */     if (getServerVersion() == 1) {
/*      */       logger.finer("Exit: Old Database Server", new Object[] { "nlsInit" });
/*      */       UniJava.uniLog("Exit UniSession::nlsInit() + Old Database Server");
/*      */       return;
/*      */     } 
/*      */     try {
/*      */       this.outPacket.write(0, 75);
/*      */       this.connection.call(this.outPacket, this.inPacket);
/*      */       this.uniReturnCode = this.inPacket.readInteger(0);
/*      */       int i = this.inPacket.readInteger(1);
/*      */       int j = this.inPacket.readInteger(2);
/*      */       logger.finest("nlsMode = {0}, nlsLCmode = {1}", new Object[] { Integer.valueOf(i), Integer.valueOf(j), "nlsInit" });
/*      */       if (i == 1) {
/*      */         this.isNLSEnabled = true;
/*      */         if (j == 1)
/*      */           this.isNLSLocalesEnabled = true; 
/*      */         this.uniDataSourceType = "UNIVERSE";
/*      */       } 
/*      */       if (i == 2) {
/*      */         this.isNLSUnidataSession = true;
/*      */         this.uniDataSourceType = "UNIDATA";
/*      */       } 
/*      */       if (this.isNLSEnabled || this.isNLSUnidataSession) {
/*      */         byte[] arrayOfByte = new byte[1];
/*      */         ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(arrayOfByte);
/*      */         InputStreamReader inputStreamReader = new InputStreamReader(byteArrayInputStream);
/*      */         String str = inputStreamReader.getEncoding();
/*      */         logger.finest("nlsmapname = {0}", new Object[] { str, "nlsInit" });
/*      */         try {
/*      */           inputStreamReader.close();
/*      */           byteArrayInputStream.close();
/*      */         } catch (Exception exception) {}
/*      */         if (!str.equals("")) {
/*      */           this.uniNLSMap = new UniNLSmap(this);
/*      */           try {
/*      */             this.uniNLSMap.setName(str);
/*      */           } catch (UniNLSException uniNLSException) {
/*      */             logger.warning("Exception occurs, nlsmapname = {0} is not empty: Default is used:{1}", new Object[] { str, uniNLSException, "nlsInit" });
/*      */             this.uniNLSMap.setName("DEFAULT");
/*      */           } 
/*      */           if (this.isNLSLocalesEnabled) {
/*      */             this.uniNLSLocale = new UniNLSlocale(this);
/*      */             try {
/*      */               Locale locale = Locale.getDefault();
/*      */               logger.finest("NLSLocales is enabled: locale = {0}", new Object[] { locale, "nlsInit" });
/*      */               this.uniNLSLocale.setName(locale);
/*      */             } catch (UniNLSException uniNLSException) {
/*      */               logger.warning("Exception occurs, isNLSLocalesEnabled is true: Default is used:{0}", new Object[] { uniNLSException, "nlsInit" });
/*      */               this.uniNLSLocale.setName("DEFAULT");
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } catch (UniRPCException uniRPCException) {
/*      */       this.isNLSEnabled = false;
/*      */       this.isNLSLocalesEnabled = false;
/*      */       this.isNLSUnidataSession = false;
/*      */     } catch (UniNLSException uniNLSException) {
/*      */       this.isNLSEnabled = false;
/*      */       this.isNLSLocalesEnabled = false;
/*      */       this.isNLSUnidataSession = false;
/*      */     } catch (Exception exception) {
/*      */       logger.warning(exception.toString(), new Object[] { "nlsInit" });
/*      */     } 
/*      */     logger.finer("Exit", new Object[] { "nlsInit" });
/*      */     UniJava.uniLog("Exit UniSession::nlsInit()");
/*      */   }
/*      */   
/*      */   private void setValue(int paramInt, String paramString) throws UniSessionException {
/*      */     logger.finer("Enter: key = {0} aNewVal = {1}", new Object[] { Integer.valueOf(paramInt), paramString, "setValue" });
/*      */     UniJava.uniLog("Enter UniSession::setValue( int key, String aNewVal )");
/*      */     synchronized (this) {
/*      */       try {
/*      */         this.outPacket.write(0, 50);
/*      */         this.outPacket.write(1, paramInt);
/*      */         this.outPacket.write(2, encode(paramString));
/*      */         this.connection.call(this.outPacket, this.inPacket);
/*      */         int i = this.inPacket.readInteger(0);
/*      */       } catch (UniRPCException uniRPCException) {
/*      */         UniJava.uniLog(uniRPCException.getMessage());
/*      */         throw new UniSessionException(uniRPCException.getErrorCode());
/*      */       } 
/*      */     } 
/*      */     logger.finer("Exit", new Object[] { "setValue" });
/*      */     UniJava.uniLog("Exit UniSession::setValue( int key, String aNewVal )");
/*      */   }
/*      */   
/*      */   protected Object clonePooled() throws UniSessionException {
/*      */     logger.finer("Enter", new Object[] { "clonePooled" });
/*      */     UniSession uniSession = null;
/*      */     uniSession = (UniSession)clone();
/*      */     uniSession.uniCommand = null;
/*      */     uniSession.uniTransaction = null;
/*      */     uniSession.uniStatus = 0;
/*      */     logger.finer("Exit", new Object[] { "clonePooled" });
/*      */     return uniSession;
/*      */   }
/*      */   
/*      */   protected boolean IsCPSupported(String paramString) {
/*      */     logger.finer("Enter", new Object[] { "IsCPSupported" });
/*      */     if (paramString.startsWith("udapi") || paramString.startsWith("uvapi")) {
/*      */       logger.finest("Exit: Connection Pool is supported", new Object[] { "IsCPSupported" });
/*      */       return true;
/*      */     } 
/*      */     logger.finest("Exit: Connection Pool is not supported", new Object[] { "IsCPSupported" });
/*      */     return false;
/*      */   }
/*      */   
/*      */   protected synchronized Date getCreationTime() {
/*      */     return this.creationTime;
/*      */   }
/*      */   
/*      */   protected synchronized void setCreationTime(Date paramDate) {
/*      */     this.creationTime = paramDate;
/*      */   }
/*      */   
/*      */   protected synchronized boolean getPooledSession() {
/*      */     return this.pooledSession;
/*      */   }
/*      */   
/*      */   protected synchronized void setPooledSession(boolean paramBoolean) {
/*      */     this.pooledSession = paramBoolean;
/*      */   }
/*      */   
/*      */   protected synchronized Date getFreedTime() {
/*      */     return this.freedTime;
/*      */   }
/*      */   
/*      */   protected synchronized void setFreedTime(Date paramDate) {
/*      */     this.freedTime = paramDate;
/*      */   }
/*      */   
/*      */   protected void initDefaultValues() {
/*      */     setRPCError(false);
/*      */     this.isNLSUnidataSession = false;
/*      */     this.uniMarkCharacters = UniTokens.defaultMarkArray;
/*      */     this.isActive = false;
/*      */     this.isNLSEnabled = false;
/*      */     this.uniCommand = null;
/*      */     this.uniTransaction = null;
/*      */     this.uniNLSLocale = null;
/*      */     this.uniNLSMap = null;
/*      */     this.uSSLD = null;
/*      */     this.blockingStrategy = 2;
/*      */     this.lockStrategy = 0;
/*      */     this.releaseStrategy = 12;
/*      */     this.uniReturnCode = 0;
/*      */     this.numOpenFiles = 0;
/*      */     this.uniStatus = 0;
/*      */     this.sslMode = 0;
/*      */     this.pooledSession = false;
/*      */     if (UniJava.isHostNameToVerify()) {
/*      */       this.uSSLD = new UniSSLDescriptor();
/*      */       this.uSSLD.setHostnameToVerify(true);
/*      */     } 
/*      */   }
/*      */   
/*      */   public String getSessionEncoding() {
/*      */     return getEncoding();
/*      */   }
/*      */   
/*      */   public void setSessionEncoding(String paramString) throws UniSessionException {
/*      */     try {
/*      */       setEncoding(paramString);
/*      */     } catch (UniConnectionException uniConnectionException) {
/*      */       throw new UniSessionException(82006);
/*      */     } 
/*      */   }
/*      */   
/*      */   public boolean isIgnoreDeviceLicense() {
/*      */     return this.isIgnoreDeviceLicense;
/*      */   }
/*      */   
/*      */   public void setIgnoreDeviceLicense(boolean paramBoolean) {
/*      */     this.isIgnoreDeviceLicense = paramBoolean;
/*      */   }
/*      */   
/*      */   public String getAltDeviceName() {
/*      */     if (this.altDeviceName == null)
/*      */       this.altDeviceName = getDeviceName(); 
/*      */     return this.altDeviceName;
/*      */   }
/*      */   
/*      */   public void setAltDeviceName(String paramString) {
/*      */     this.altDeviceName = paramString;
/*      */   }
/*      */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniobjects\UniSession.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */