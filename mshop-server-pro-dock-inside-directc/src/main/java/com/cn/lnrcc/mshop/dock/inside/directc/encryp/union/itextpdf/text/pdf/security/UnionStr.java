package com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.itextpdf.text.pdf.security;

//import TestAPI.Xncs;

public class UnionStr {
	
	public static void printHex(String mess,byte [] bcdhex)
	{
		if(bcdhex == null)
		{
			System.out.println(mess+"null");
			return;
		}
		printHex(mess,bcdhex,bcdhex.length);
	}
	
	public static void printHex(String mess,byte [] bcdhex,int n)
	{
		if(n <= 0)
			return;
		if(n > bcdhex.length)
		{
			n = bcdhex.length;
			String str = bcdhex_to_aschex(bcdhex);
			System.out.println(mess + str);
		}
		else {
			byte [] tb = new byte[n];
			System.arraycopy(bcdhex, 0, tb, 0, n);
			String str = bcdhex_to_aschex(tb);
			System.out.println(mess + str);
		}
	}
	
	public static String bcdhex_to_aschex(byte[] bcdhex) {
		byte[] aschex = { 0, 0 };
		String res = "";
		String tmp = "";
		for (int i = 0; i < bcdhex.length; i++) {
			aschex[1] = hexLowToAsc(bcdhex[i]);
			aschex[0] = hexHighToAsc(bcdhex[i]);
			tmp = new String(aschex);
			res += tmp;
		}
		return res;
	}

	public static byte hexLowToAsc(byte xxc) {
		xxc &= 0x0f;
		if (xxc < 0x0a)
			xxc += '0';
		else
			xxc += 0x37;
		return (byte) xxc;
	}

	public static byte hexHighToAsc(int xxc) {
		xxc &= 0xf0;
		xxc = xxc >> 4;
		if (xxc < 0x0a)
			xxc += '0';
		else
			xxc += 0x37;
		return (byte) xxc;
	}

	public static byte[] aschex_to_bcdhex(String aschex) {
		byte[] aschexByte = aschex.getBytes();
		int j = 0;
		if (aschexByte.length % 2 == 0) {
			j = aschexByte.length / 2;
			byte[] resTmp = new byte[j];
			for (int i = 0; i < j; i++) {
				resTmp[i] = ascToHex(aschexByte[2 * i], aschexByte[2 * i + 1]);
			}
			return resTmp;

		} else {
			j = aschexByte.length / 2 + 1;
			byte[] resTmp = new byte[j];
			for (int i = 0; i < j - 1; i++) {
				resTmp[i] = ascToHex((byte) aschexByte[2 * i],
						(byte) aschexByte[2 * i + 1]);
			}
			resTmp[j - 1] = ascToHex((byte) aschexByte[2 * (j - 1)], (byte) 0);
			return resTmp;
		}
	}

	public static byte ascToHex(byte ch1, byte ch2) {
		byte ch;
		if (ch1 >= 'A')
			ch = (byte) ((ch1 - 0x37) << 4);
		else
			ch = (byte) ((ch1 - '0') << 4);
		if (ch2 >= 'A')
			ch |= (byte) (ch2 - 0x37);
		else
			ch |= (byte) (ch2 - '0');
		return ch;
	}
	
	
	public static byte[] intToByteArray(int i) {   
		  byte[] result = new byte[4];   
		  //�ɸ�λ����λ
		  result[0] = (byte)((i >> 24) & 0xFF);
		  result[1] = (byte)((i >> 16) & 0xFF);
		  result[2] = (byte)((i >> 8) & 0xFF); 
		  result[3] = (byte)(i & 0xFF);
		  return result;
		}
	
	
	public static byte[] bytescat(byte[] b2,byte[] b1)
	{
		byte[]  dest;
		int offset;
		dest = new byte[b1.length + b2.length];
		System.arraycopy(b1, 0, dest, 0, b1.length);
		offset = b1.length;
		System.arraycopy(b2, 0, dest, offset, b2.length);
		return dest;
	}
	
	/* ȡ�ַ������λ*/
    public static String strRight(String str, int lastNum) {
        int len;
        String toStr;
        if (str == null) {
            return null;
        }
        toStr = str.trim();
        len = toStr.length();
        if (len < lastNum) {
            return null;
        }
        toStr = toStr.substring(len - lastNum, len);
        return toStr;
    }
    
    public static byte[] bytescat(byte b2,byte[] b1)
	{
		byte[]  dest;
		int offset;
		dest = new byte[1 + b1.length];
		System.arraycopy(b1, 0, dest, 0, b1.length);
		offset = b1.length;
		dest[offset] = b2;
		return dest;
	}
    
    public static byte[] bytesInit(byte t)
    {
    	byte bt[] = new byte[1];
    	bt[0] = t;
    	return bt;
    }
	

    public static boolean UnionIsValidTimeHHMMSSStr(String timeStr)
    {
    	int	tmp,hh,mm,ss;
    	if (timeStr == null || timeStr.length() != 6)
    		return(false);
    	
    	for(tmp = 0; tmp < 6; tmp++)
    		if (timeStr.charAt(tmp) < '0' || timeStr.charAt(tmp) > '9')
    			return(false);
    	
    	hh = Integer.parseInt(timeStr.substring(0,2));
    	if ((hh < 0) || (hh > 23))
    		return(false);
    	mm = Integer.parseInt(timeStr.substring(2,4)); 
    	if ((mm < 0) || (mm > 59))
    		return(false);
    	ss = Integer.parseInt(timeStr.substring(4,6)); 
    	if ((ss < 0) || (ss > 59))
    		return(false);
    	return true;
    }
      


    public static boolean UnionIsValidFullDateStr(String dateStr)
    {
    	int	tmp,month,day,year;
    	  
    	if (dateStr == null || dateStr.length() != 8)
    		return(false);
    	
    	for(tmp = 0; tmp < 8; tmp++)
    	{
    		if (dateStr.charAt(tmp) < '0' || dateStr.charAt(tmp) > '9')
    		{
    			return(false);
    		}
    	}
    	month =  Integer.parseInt(dateStr.substring(4,6));
    	if ((month < 1) || (month > 12))
    		return(false);
    	day = Integer.parseInt(dateStr.substring(6,8));
    	if ((day  < 1) || (day > 31))
    		return(false);
    	switch (month)
    	{
    		case 1:
    		case 3:
    		case 5:
    		case 7:
    		case 8:
    		case 10:
    		case 12:
    			return(true);
    		case 4:
    		case 6:
    		case 9:
    		case 11:
    			if (day <= 30)
    				return(true);
    			else
    				return(false);
    		case 2:
    			year = Integer.parseInt(dateStr.substring(0,4));
    			if (year % 400 == 0 || ((year % 4 == 0) && (year % 100 != 0)))
    			{
    				if (day <= 29)
    					return(true);
    				else
    					return(false);
    			}
    			else
    			{
    				if (day <= 28)
    					return(true);
    				else
    					return(false);
    			}
    		default:
    			return(false);
    	}
    }
    
    public static String UnionConvertBeiJinTime2CrtTime(String bjTime)
    {
    	int  sss;
    	if ( bjTime == null || (bjTime.length() != 14 && bjTime.length() != 17))
    		return null;
    	 
    	if(!UnionIsValidFullDateStr(bjTime.substring(0,8)))
    		return null;
 
    	if(!UnionIsValidTimeHHMMSSStr(bjTime.substring(8,14)))
    	    return null;
    	
    	if(bjTime.length() == 14)
    		return bjTime+"000";
    	if(bjTime.length() == 17)
    	{
    		sss = Integer.parseInt(bjTime.substring(14));
    		if(sss <0 || sss >999)
    			return null;
    	}
    	return bjTime;
    }

    public static String UnionConvertBeiJinTime2CrtTimeZ(String bjTime)
    {
    	int yyyy,Mon,dd,hh,mm,ss;
    	String timeZ = "";
    	 
    	if ( bjTime == null || bjTime.length() != 14)
    		return null;
    	 
    	if(!UnionIsValidFullDateStr(bjTime.substring(0,8)))
    		return null;
 
    	if(!UnionIsValidTimeHHMMSSStr(bjTime.substring(8)))
    	    return null;
    	
    	yyyy =  Integer.parseInt(bjTime.substring(0,4));
    	if(yyyy < 1970 || yyyy > 2050)
    		return null;
    	Mon = Integer.parseInt(bjTime.substring(4,6));
    	dd = Integer.parseInt(bjTime.substring(6,8));
    	hh = Integer.parseInt(bjTime.substring(8,10));
    	mm = Integer.parseInt(bjTime.substring(10,12));
    	ss = Integer.parseInt(bjTime.substring(12,14));
    	
    	hh -= 8;
    	if(hh < 0)
    	{
    		hh += 24;
    		dd -= 1;
    		if(dd < 1)
    		{
    			dd = 31;
    			Mon -= 1;
    			if(Mon < 1)
    			{
    				Mon = 12;
    			    yyyy -= 1;
    			}
    			else if(Mon == 4 || Mon == 6 || Mon == 9 || Mon == 11)
    				dd = 30;
    			else if(Mon == 2) {
    			  if (yyyy % 400 == 0 || ((yyyy % 4 == 0) && (yyyy % 100 != 0)))
    			  {
    				 dd = 29;
    			  }
    			  else
    				  dd =28;
    			}
    		}
    	}
    	 
    	String tt = "00";
    	timeZ = strRight(tt+yyyy,2) + strRight(tt+Mon,2) + strRight(tt+dd,2) + strRight(tt+hh,2) + strRight(tt+mm,2) + strRight(tt+ss,2);
    	timeZ += "Z";
    	return timeZ;
    }
    


    public static String UnionConvertCrtTimeZtoBeiJin(String timeZ)
    {
      String bjTime = "";
      int tmp = 0;
 	  if (timeZ == null || timeZ.length() != 13)
 		  return null;
 	  String dateStr;
 	  int yyyy,Mon,dd,hh,mm,ss;
 	  

 	  for(tmp = 0; tmp < 12; tmp++)
 		if (timeZ.charAt(tmp) < '0' || timeZ.charAt(tmp) > '9')
 			return(null);
 	 
 	 	yyyy =  Integer.parseInt(timeZ.substring(0,2));
 	 	if(yyyy < 50)
 	 		yyyy += 100;
 	 	yyyy += 1900;
 	 	
 	 	dateStr = ""+yyyy+timeZ.substring(2,6);
 	 	if(!UnionIsValidFullDateStr(dateStr))
  		   return null;
 	 	
  	   if(!UnionIsValidTimeHHMMSSStr(timeZ.substring(6,12)))
  	    return null;
  	   
 	 	Mon = Integer.parseInt(timeZ.substring(2,4));
 	 	dd = Integer.parseInt(timeZ.substring(4,6));
 	 	hh = Integer.parseInt(timeZ.substring(6,8));
 	 	mm = Integer.parseInt(timeZ.substring(8,10));
 	 	ss = Integer.parseInt(timeZ.substring(10,12));
 	     
 	 	if(timeZ.charAt(12) == 'Z')
 	 	{
 	 		hh += 8;
 	 		if(hh >= 24)
 	    	{
 	    		hh -= 24;
 	    		dd += 1;
 	    		if(Mon == 1 || Mon == 3 || Mon == 5 || Mon == 7 || Mon == 8 || Mon == 10 || Mon == 12)
 	    		{
 	    			if(dd > 31)
 	    			{
 	    				dd = 1;
 	    			    Mon += 1;
 	    			    if(Mon > 12)
 	    			    {
 	    			    	Mon = 1;
 	    			    	yyyy += 1;
 	    			    }
 	    			}
 	    		}
 	    		else if(Mon == 4 || Mon == 6 || Mon == 9 || Mon == 11)
 	    		{
 	    			if(dd > 30)
 	 	    		{
 	    				dd = 1;
 	    				Mon += 1;
 	 	    		}
 	    		}
 	    		else if(Mon == 2)
 	    		{
 	    			boolean day29Flag = false;
 	    			if (yyyy % 400 == 0 || ((yyyy % 4 == 0) && (yyyy % 100 != 0)))
 	    				day29Flag = true;
 	    			
 	    			if(day29Flag)
 	    			{
 	    			   if(dd > 29)	
 	    			   {
 	    				  dd = 1;
 	    				  Mon += 1;
 	    			   }
 	    			}
 	    			else {
 	    			   if(dd > 28)	
  	    			   {
  	    				  dd = 1;
  	    				  Mon += 1;
  	    			   }
 	    			}
 	    		}
 	    	}
 	 	}
 	   
 	 	String tt = "00";
 	 	bjTime = strRight(tt+yyyy,4) + strRight(tt+Mon,2) + strRight(tt+dd,2) + strRight(tt+hh,2) + strRight(tt+mm,2) + strRight(tt+ss,2);
    	
 	   return bjTime;
    }
    

    public static byte [] UnionAsn1Len(int len)
	{
		int ret = 0;
		byte [ ] buff = new byte[10];
		byte [ ] asn1Len = null;
		if(len > 0xFFFFFF)
		{
			return null;
		}else if(len > 0xFFFF && len <=0xFFFFFF)
		{
			buff[0] = (byte)0x83;
			buff[1] = (byte)((len & 0xFF0000) >> 16);
			buff[2] = (byte)((len & 0x00FF00) >> 8);
			buff[3] = (byte)(len & 0x0000FF);
			ret  =4;
			
		}else if (len > 0xFF && len <= 0xFFFF)
		{
			buff[0] = (byte)0x82;
			buff[1] = (byte)((len & 0xFF00) >> 8);
			buff[2] = (byte)(len & 0x00FF);
			ret  =3;
		}
		else {
			if ((len & 0x80) != 0)
			{
				buff[0] = (byte)0x81;
				buff[1] = (byte)len;
				ret = 2;
			}
			else {
				buff[0] = (byte)len;
				ret = 1;
			}
		}
		asn1Len = new byte[ret];
		System.arraycopy(buff, 0, asn1Len, 0, ret);
		return asn1Len;
	}
    
  /*
    ���ܣ�ȡDER��ʽ��ָʾ�ĳ���,��֮���������ڵ�ַ��λ��
    ���룺
    	derByte��der��ʽ���ַ���
    	offsetOfDer: derByte��ƫ����
    	leftByteLen��derByte��ʣ�೤��
    �����
    	���ִ��ĵ�һ������ֵ���ڵ�ַ��λ��
    ���أ�
    	>= �ɹ�����ʾDER��ʽ��ָʾ�ĳ���
    	< 0. ʧ��
   */
    public static int UnionFetchLenOfDerVal(byte []derByte,int offsetOfDer,int leftByteLen,int []locationOfVal) 
    {
    		// �ж���һ���ֵĳ���
    		int lenOfNextPart = 0;
    		int bitsOfLenFlag = 0;
    		int i = 0;
    		int lenOfStr = 0;
    		int offset = 0;

    		offset = offsetOfDer;
    		if (derByte == null || offsetOfDer > derByte.length || locationOfVal == null || locationOfVal.length < 1)
    		{
    			//System.out.println("UnionFetchLenOfDerVal::err -1");
    			return -1;
    		}

    		if ((derByte[offset] & 0xFF) <= 0x80) {
    			lenOfNextPart = (derByte[offset] & 0xFF);
    			offset++;
    		} else {
    			// ����ָʾλ
    			bitsOfLenFlag = (derByte[offset] & 0xFF) - 0x80;
    			offset++;
    			if (offset + bitsOfLenFlag > leftByteLen)
    			{
    				//System.out.println("UnionFetchLenOfDerVal::err -2,leftByteLen=["+leftByteLen+"]");
    				return -2;
    			}

    			for (i = 0, lenOfNextPart = 0; i < bitsOfLenFlag; i++, offset++)
    				lenOfNextPart += ((derByte[offset] & 0xFF) << ((bitsOfLenFlag - i - 1) * 8));
    		}
    		lenOfStr = lenOfNextPart + offset - offsetOfDer;
    		if (lenOfStr > leftByteLen) {
    			//System.out.println("UnionFetchLenOfDerVal::err -3, lenOfStr["+lenOfStr+"] leftByteLen[" +leftByteLen + "]");
    			return -3;
    		}
    		locationOfVal[0] = offset-offsetOfDer;
    		return lenOfNextPart;
    }
    

    public static byte [] UnionGetNextValOfDer(byte []derByte,int offsetByte,int leftByteLen,int derType,int []locationOfVal)
    {
    		int lenOfNextPart = 0;
    		int offset = offsetByte;
    		byte [] pval = null;
    	    if(derByte == null || derByte.length < 2 || locationOfVal == null || locationOfVal.length < 1)
    	    	return null;
    		if ((derByte[offset] & 0xFF) != derType) {
    			return null;
    		}
    		offset++;

    		if ( (lenOfNextPart = UnionFetchLenOfDerVal(derByte,offset,leftByteLen-offset+offsetByte,locationOfVal)) < 0)
    		{
    			//System.out.println("in UnionGetNextValOfDer::lenOfNextPart="+lenOfNextPart+"]");
    			return null;
    		}
    		offset += locationOfVal[0];
    		 
    		pval = new byte[lenOfNextPart];
    		System.arraycopy(derByte,offset,pval,0,lenOfNextPart);
    		offset += lenOfNextPart;
    		 
    		locationOfVal[0] = offset-offsetByte;
    		return pval;
    }

    
    public static final String LeftAddZero(String s,int TotalLen)
	{
		String sTemp="";
		int l=s.length();
		if(l>=TotalLen) return s;
		else{
			int j=TotalLen-l;
			
			for(int i=0;i<j;i++)
			{
				sTemp+="0";
			}
			sTemp+=s;
		}
		return sTemp;
	}
    

    public static boolean ipCheck(String text) {
        if (text != null && text.length() !=0 ) {

            String regex = "^(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|[1-9])\\." +
                           "(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\." +
                           "(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\." +
                           "(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)$";

            if (text.matches(regex)) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

	public static void main(String[] args) throws Exception {
		byte[] a1;
		String t1 = "hello";
		String t2 = " world";
		String t3;
		a1 = UnionStr.bytescat(t1.getBytes(), t2.getBytes());
		//a1 = str.bytescat(a1, a1);
		t3 = new String(a1);
		System.out.println("t3=["+t3+"]");
		byte[] reqbuf = new byte[0];
		System.out.println("t3=["+reqbuf.length+"]");
		
		System.out.println("t="+UnionConvertCrtTimeZtoBeiJin(UnionStr.UnionConvertBeiJinTime2CrtTimeZ("20000101021108")));
		System.out.println("t="+UnionConvertCrtTimeZtoBeiJin(UnionStr.UnionConvertBeiJinTime2CrtTimeZ("20000301021108")));
		System.out.println("t="+UnionConvertCrtTimeZtoBeiJin(UnionStr.UnionConvertBeiJinTime2CrtTimeZ("20040229121108")));
		System.out.println("t="+UnionConvertCrtTimeZtoBeiJin(UnionStr.UnionConvertBeiJinTime2CrtTimeZ("20040301021108")));
	}
}
