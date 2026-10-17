package com.spire.presentation.packages;

@sprtea
public class sprqdn {
   private static long[] spr_u2031_;

   public static long spr_u21C7__u2502_/* $VF was: spr⇇│ */(spreen spreen, int i) {
      if (spreen == null) {
         throw new NullPointerException("stream");
      }

      long j = 0L;
      int k = i;
      int l;
      if ((l = (int)(spreen.spr_u2031__u2013_/* $VF was: spr‱– */() - spreen.spr_u25A6_/* $VF was: spr▦ */())) >= i && i >= 0) {
         byte[] abyte1 = new byte[Math.min(l, 4096)];
         boolean flag = true;
         byte[] abyte = abyte1;
         int k1 = k;

         while (k1 > 0) {
            int i1 = Math.min(k, 4096);
            int j1;
            if ((j1 = spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, i1)) == 0) {
               throw new sprovm(sprpch.spr_u2156__u201C_/* $VF was: spr⅖“ */("\td(*#lly8x)k!*>o-i$o("));
            }

            j = spr_u25A5__u2502_/* $VF was: spr▥│ */(abyte, 0, j1, j);
            k1 = k -= j1;
         }

         return j;
      } else {
         throw new IllegalArgumentException(sprnraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("n?L?S;J;L~P?S;\u0004~R;P9J6"));
      }
   }

   public static long spr_u25A5__u2502_/* $VF was: spr▥│ */(byte[] abyte, int i, int j, long k) {
      if (abyte == null) {
         throw new NullPointerException(sprnraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\+X8[,"));
      }

      k = ~k & 4294967295L;
      int l = i;
      int i1 = i + j;

      for (int l1 = l; l1 < i1; l1 = l) {
         long j1 = spr_u2031_[(int)((k ^ abyte[l]) & 255L)];
         long k1 = k >> 8;
         l++;
         k = k1 ^ j1;
      }

      return ~k & 4294967295L;
   }

   static {
      long[] along = new long[256];
      boolean flag = true;
      along[0] = 0L;
      along[1] = 1996959894L;
      along[2] = 3993919788L;
      along[3] = 2567524794L;
      along[4] = 124634137L;
      along[5] = 1886057615L;
      along[6] = 3915621685L;
      along[7] = 2657392035L;
      along[8] = 249268274L;
      along[9] = 2044508324L;
      along[10] = 3772115230L;
      along[11] = 2547177864L;
      along[12] = 162941995L;
      along[13] = 2125561021L;
      along[14] = 3887607047L;
      along[15] = 2428444049L;
      along[16] = 498536548L;
      along[17] = 1789927666L;
      along[18] = 4089016648L;
      along[19] = 2227061214L;
      along[20] = 450548861L;
      along[21] = 1843258603L;
      along[22] = 4107580753L;
      along[23] = 2211677639L;
      along[24] = 325883990L;
      along[25] = 1684777152L;
      along[26] = 4251122042L;
      along[27] = 2321926636L;
      along[28] = 335633487L;
      along[29] = 1661365465L;
      along[30] = 4195302755L;
      along[31] = 2366115317L;
      along[32] = 997073096L;
      along[33] = 1281953886L;
      along[34] = 3579855332L;
      along[35] = 2724688242L;
      along[36] = 1006888145L;
      along[37] = 1258607687L;
      along[38] = 3524101629L;
      along[39] = 2768942443L;
      along[40] = 901097722L;
      along[41] = 1119000684L;
      along[42] = 3686517206L;
      along[43] = 2898065728L;
      along[44] = 853044451L;
      along[45] = 1172266101L;
      along[46] = 3705015759L;
      along[47] = 2882616665L;
      along[48] = 651767980L;
      along[49] = 1373503546L;
      along[50] = 3369554304L;
      along[51] = 3218104598L;
      along[52] = 565507253L;
      along[53] = 1454621731L;
      along[54] = 3485111705L;
      along[55] = 3099436303L;
      along[56] = 671266974L;
      along[57] = 1594198024L;
      along[58] = 3322730930L;
      along[59] = 2970347812L;
      along[60] = 795835527L;
      along[61] = 1483230225L;
      along[62] = 3244367275L;
      along[63] = 3060149565L;
      along[64] = 1994146192L;
      along[65] = 31158534L;
      along[66] = 2563907772L;
      along[67] = 4023717930L;
      along[68] = 1907459465L;
      along[69] = 112637215L;
      along[70] = 2680153253L;
      along[71] = 3904427059L;
      along[72] = 2013776290L;
      along[73] = 251722036L;
      along[74] = 2517215374L;
      along[75] = 3775830040L;
      along[76] = 2137656763L;
      along[77] = 141376813L;
      along[78] = 2439277719L;
      along[79] = 3865271297L;
      along[80] = 1802195444L;
      along[81] = 476864866L;
      along[82] = 2238001368L;
      along[83] = 4066508878L;
      along[84] = 1812370925L;
      along[85] = 453092731L;
      along[86] = 2181625025L;
      along[87] = 4111451223L;
      along[88] = 1706088902L;
      along[89] = 314042704L;
      along[90] = 2344532202L;
      along[91] = 4240017532L;
      along[92] = 1658658271L;
      along[93] = 366619977L;
      along[94] = 2362670323L;
      along[95] = 4224994405L;
      along[96] = 1303535960L;
      along[97] = 984961486L;
      along[98] = 2747007092L;
      along[99] = 3569037538L;
      along[100] = 1256170817L;
      along[101] = 1037604311L;
      along[102] = 2765210733L;
      along[103] = 3554079995L;
      along[104] = 1131014506L;
      along[105] = 879679996L;
      along[106] = 2909243462L;
      along[107] = 3663771856L;
      along[108] = 1141124467L;
      along[109] = 855842277L;
      along[110] = 2852801631L;
      along[111] = 3708648649L;
      along[112] = 1342533948L;
      along[113] = 654459306L;
      along[114] = 3188396048L;
      along[115] = 3373015174L;
      along[116] = 1466479909L;
      along[117] = 544179635L;
      along[118] = 3110523913L;
      along[119] = 3462522015L;
      along[120] = 1591671054L;
      along[121] = 702138776L;
      along[122] = 2966460450L;
      along[123] = 3352799412L;
      along[124] = 1504918807L;
      along[125] = 783551873L;
      along[126] = 3082640443L;
      along[127] = 3233442989L;
      along[128] = 3988292384L;
      along[129] = 2596254646L;
      along[130] = 62317068L;
      along[131] = 1957810842L;
      along[132] = 3939845945L;
      along[133] = 2647816111L;
      along[134] = 81470997L;
      along[135] = 1943803523L;
      along[136] = 3814918930L;
      along[137] = 2489596804L;
      along[138] = 225274430L;
      along[139] = 2053790376L;
      along[140] = 3826175755L;
      along[141] = 2466906013L;
      along[142] = 167816743L;
      along[143] = 2097651377L;
      along[144] = 4027552580L;
      along[145] = 2265490386L;
      along[146] = 503444072L;
      along[147] = 1762050814L;
      along[148] = 4150417245L;
      along[149] = 2154129355L;
      along[150] = 426522225L;
      along[151] = 1852507879L;
      along[152] = 4275313526L;
      along[153] = 2312317920L;
      along[154] = 282753626L;
      along[155] = 1742555852L;
      along[156] = 4189708143L;
      along[157] = 2394877945L;
      along[158] = 397917763L;
      along[159] = 1622183637L;
      along[160] = 3604390888L;
      along[161] = 2714866558L;
      along[162] = 953729732L;
      along[163] = 1340076626L;
      along[164] = 3518719985L;
      along[165] = 2797360999L;
      along[166] = 1068828381L;
      along[167] = 1219638859L;
      along[168] = 3624741850L;
      along[169] = 2936675148L;
      along[170] = 906185462L;
      along[171] = 1090812512L;
      along[172] = 3747672003L;
      along[173] = 2825379669L;
      along[174] = 829329135L;
      along[175] = 1181335161L;
      along[176] = 3412177804L;
      along[177] = 3160834842L;
      along[178] = 628085408L;
      along[179] = 1382605366L;
      along[180] = 3423369109L;
      along[181] = 3138078467L;
      along[182] = 570562233L;
      along[183] = 1426400815L;
      along[184] = 3317316542L;
      along[185] = 2998733608L;
      along[186] = 733239954L;
      along[187] = 1555261956L;
      along[188] = 3268935591L;
      along[189] = 3050360625L;
      along[190] = 752459403L;
      along[191] = 1541320221L;
      along[192] = 2607071920L;
      along[193] = 3965973030L;
      along[194] = 1969922972L;
      along[195] = 40735498L;
      along[196] = 2617837225L;
      along[197] = 3943577151L;
      along[198] = 1913087877L;
      along[199] = 83908371L;
      along[200] = 2512341634L;
      along[201] = 3803740692L;
      along[202] = 2075208622L;
      along[203] = 213261112L;
      along[204] = 2463272603L;
      along[205] = 3855990285L;
      along[206] = 2094854071L;
      along[207] = 198958881L;
      along[208] = 2262029012L;
      along[209] = 4057260610L;
      along[210] = 1759359992L;
      along[211] = 534414190L;
      along[212] = 2176718541L;
      along[213] = 4139329115L;
      along[214] = 1873836001L;
      along[215] = 414664567L;
      along[216] = 2282248934L;
      along[217] = 4279200368L;
      along[218] = 1711684554L;
      along[219] = 285281116L;
      along[220] = 2405801727L;
      along[221] = 4167216745L;
      along[222] = 1634467795L;
      along[223] = 376229701L;
      along[224] = 2685067896L;
      along[225] = 3608007406L;
      along[226] = 1308918612L;
      along[227] = 956543938L;
      along[228] = 2808555105L;
      along[229] = 3495958263L;
      along[230] = 1231636301L;
      along[231] = 1047427035L;
      along[232] = 2932959818L;
      along[233] = 3654703836L;
      along[234] = 1088359270L;
      along[235] = 936918000L;
      along[236] = 2847714899L;
      along[237] = 3736837829L;
      along[238] = 1202900863L;
      along[239] = 817233897L;
      along[240] = 3183342108L;
      along[241] = 3401237130L;
      along[242] = 1404277552L;
      along[243] = 615818150L;
      along[244] = 3134207493L;
      along[245] = 3453421203L;
      along[246] = 1423857449L;
      along[247] = 601450431L;
      along[248] = 3009837614L;
      along[249] = 3294710456L;
      along[250] = 1567103746L;
      along[251] = 711928724L;
      along[252] = 3020668471L;
      along[253] = 3272380065L;
      along[254] = 1510334235L;
      along[255] = 755167117L;
      spr_u2031_ = along;
   }

   public static long[] spr_u00A9__u2503_/* $VF was: spr©┃ */(long i) {
      long[] along1 = new long[256];
      boolean flag = true;
      long[] along = along1;

      long j;
      for (long i1 = j = 0L; (i1 & 4294967295L) < 256L; i1 = ++j) {
         long k = j;
         long l;
         long j1 = l = 8L;

         while ((j1 & 4294967295L) >= 1L) {
            long k1;
            if ((k & 4294967295L & 1L) != 0L) {
               k = (k & 4294967295L) >> 1 ^ i & 4294967295L;
               k1 = l;
            } else {
               k = (k & 4294967295L) >> 1;
               k1 = l;
            }

            j1 = l = k1 - 1L;
         }

         along[(int)j] = k;
      }

      return along;
   }
}
