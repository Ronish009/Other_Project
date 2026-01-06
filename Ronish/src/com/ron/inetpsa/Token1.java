package com.ron.inetpsa;

import java.util.Arrays;
import java.util.StringTokenizer;
import java.util.stream.Stream;

public class Token1 {

	public static void main(String[] args) {
		String a1 = "3.0,3.1,3.2,3.4,3.6,4.0,4.1,5.0,5.1,6.0,6.1,7.0,7.1,7.2,7.3|3.0,3.1,3.2,3.4,3.6,4.0,4.1,5.0,5.1,6.0,6.1,7.0,7.1,7.2,7.3|2.1,3.0,3.1,3.2,4.0,4.1|1.0,1.1|1.1,2.0|5.0,5.1,6.0,7.0,7.0A,7.1,7.2|5.0,5.1,6.0,7.0,7.1,7.2|5.0,5.1,6.0,7.0,7.0A,7.1,7.2|4.2,4.2A,4.4,4.6|1.0,1.1,1.2,2.0|3.1,3.2,4.0,4.1|1.0|1.0|8.0|8.0|8.0|1.0,4.0,5.1,6.1,7.0|1.0,2.2,2.3|2.0,2.2,2.3|2.7|8.0,8.1,8.2,9.0,9.1,9.2,10.0,10.1,11.0,11.1,12.0,12.2,13.0,13.0.4,13.1,14.0,14.0.8,22.12,23.3,23.6|1.0,1.1,1.9|1.0,4.0,6.1,7.0,6.1A|4.0,5.0,5.1,5.5,6.0,7.0,8.0,8.1,8.2,9.0,9.1,9.2,10.0,10.1,11.0,11.1,12.0,12.2,13.0,13.0.4,13.1,14.0,14.0.8,14.1,22.12,23.3,23.6|8.0,8.1,8.2,9.0,9.1,9.2,10.0,10.1,11.0,11.1,12.0,12.2,13.0,13.0.4,13.1,14.0,14.0.8,14.1|8.0,8.1,8.2,9.0,9.1,9.2,10.0,10.1,11.0,11.1,12.0,12.2,13.0,13.0.4,13.1,14.0,14.0.8,22.12,23.3,23.6|5.1,6.0,6.1,7.0,7.1,7.2,7.3|5.1,6.0,6.1,7.0,7.1,7.2,7.3|9.0|1.0,1.1,2.0|8.2,8.3,8.4,8.5,9.0|8.0|1.0,2.0,4.0|1.0,1.1,1.2,2.0,3.0,4.0,23.6|1.0,1.1,1.2,1.3,2.0,2.1|10.0,22.3,23.3|3.0,3.1,3.2,4.0,5.0,5.0.4,5.1,5.2,6.0,6.0.8,22.12,23.3,23.6|1.0,2.0|1.1,1.2,2.0,2.1,2.2,3.0,3.1,4.0,4.1,4.2,22.12,23.6|1.1,1.2,2.0,2.1,2.2,3.0,3.1,4.0,4.1,4.2,22.12,23.6|2.2,3.0,3.1,4.0,4.1,4.2,22.12,23.6|22.12,23.6|1.0,2.0,2.1,23.6|2.0,2.1,2.2,3.0,3.1,4.0,4.1,4.2,5.0,5.1|2.0,2.1,2.2,3.0,3.1,4.0,4.1,4.2,5.0,5.1|2.0,2.1,2.2,3.0,3.1,4.0,4.1,4.2,5.0,5.1|2.0,2.1,2.2,3.0,3.1,4.0,4.1,4.2,5.0,5.1|2.1";
		String a2 = "1850TSS-320|1850TSS-160|1850TSS-100|1830PSS-1|1850TSS-15|1850TSS-5-EIU|1850TSS-5-SIU|1850TSS-5-TIU|1620-LM|1850TSS-160C|1850TSS-100C|1870TTS|1830PSS-1-AHP|7750-SR12|7750-SR7|7750-SR1|1850TSS-5C|1646SMC|1646SM|1540-LINA|1830PSS-4|1830PSS-1-MSAH|1850TSS-5R|1830PSS|1830PSS-OCS|1830PSS-PHN|1850TSS-320H|1850TSS-160H|1830SLTE|1830LX|1830VWM|1850TSS-320T|1830PSI-2T|1830PSD|Wavelite|7210SAS-K|1830PSI-M|1830LX-OSC-WC|1830ONE-Agg|1830ONE-Hub|1830ONE-mROADM|1830ONE-2m|1830TPS|LM1-AGG|LM1-HUB|LM1-WDM|LM1-OTN|7210SAS-24";
		StringTokenizer neReleasesToken = new StringTokenizer(a1,"|", false);  //3.0,3.1,3.2,3.4,3.6,4.0,4.1,5.0,5.1,6.0,6.1,7.0,7.1,7.2,7.3
		int listSize = 0;
		while (neReleasesToken.hasMoreElements())
		{
		   	StringTokenizer neReleaseToken = new StringTokenizer(neReleasesToken.nextElement().toString(),",", false);
			listSize+=neReleaseToken.countTokens();
		}
		StringTokenizer neTypeToken = new StringTokenizer(a2,"|", false);
		neReleasesToken = new StringTokenizer(a1,"|", false);
		String supportedNeTypeReleaseList[][]=null;
		supportedNeTypeReleaseList = new String[listSize][2];
		int i = 0;
		while (neTypeToken.hasMoreElements())
		{
			String neType = "";
			neType += neTypeToken.nextElement();
			StringTokenizer neReleaseToken = new StringTokenizer(neReleasesToken.nextElement().toString(),",", false);
			while (neReleaseToken.hasMoreElements())
			{
				String neRelease="";
				neRelease += neReleaseToken.nextElement();
				supportedNeTypeReleaseList[i][0] = neType;
				supportedNeTypeReleaseList[i][1] = neRelease;
				i++;
			}
		}
		System.out.println(Arrays.deepToString(supportedNeTypeReleaseList));
	}
	}


