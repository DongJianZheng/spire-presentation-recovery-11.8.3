package com.spire.presentation.packages;

import com.spire.presentation.SaveToHtmlOption;

public abstract class sprhjda extends sprndda {
   private byte[] spr_u2018_;
   private sprhdda spr_u2020_ = sprhdda.spr_uFE34_;
   private boolean spr_u2026_;
   private char[] spr_u203C_;
   private int spr_u201D_;
   private sprxbda spr_u2031_;

   public abstract boolean spr_u250D__u215C_/* $VF was: spr┍⅜ */(byte[] abyte, int i, byte b0, boolean[] aboolean, sprxbda[] asprxbda);

   @Override
   public int spr_u2538__u2019_/* $VF was: spr┸’ */(byte[] abyte, int i, int j, boolean k) {
      if (abyte == null) {
         throw new sprkyja(sprtno.spr_u2156__u201C_/* $VF was: spr⅖“ */("p3f/a"));
      }

      if (i >= 0 && i <= abyte.length) {
         if (j >= 0 && j <= abyte.length - i) {
            char[] achar1 = new char[j];
            boolean flag = true;
            char[] achar = achar1;
            return this.spr_u2533__u215C_/* $VF was: spr┳⅜ */(abyte, i, j, achar, 0, (boolean)k);
         } else {
            throw new sprawja("count");
         }
      } else {
         throw new sprawja("index");
      }
   }

   public sprhjda() {
      byte[] abyte = new byte[3];
      boolean flag1 = true;
      this.spr_u2018_ = abyte;
      this.spr_u201D_ = 0;
      char[] achar = new char[3];
      boolean flag = true;
      this.spr_u203C_ = achar;
      this.spr_u2031_ = sprxbda.spr_u2026_;
      this.spr_u2026_ = false;
   }

   public char spr_u250B__u215C_/* $VF was: spr┋⅜ */(byte i) {
      switch (i & 0xFF) {
         case 33:

            char c125 = '｡';
            return '｡';
         case 34:
            char c124 = '｢';
            return '｢';
         case 35:
            char c123 = '｣';
            return '｣';
         case 36:
            char c122 = '､';
            return '､';
         case 37:
            char c121 = '･';
            return '･';
         case 38:
            char c120 = 'ｦ';
            return 'ｦ';
         case 39:
            char c119 = 'ｧ';
            return 'ｧ';
         case 40:
            char c118 = 'ｨ';
            return 'ｨ';
         case 41:
            char c117 = 'ｩ';
            return 'ｩ';
         case 42:
            char c116 = 'ｪ';
            return 'ｪ';
         case 43:
            char c115 = 'ｫ';
            return 'ｫ';
         case 44:
            char c114 = 'ｬ';
            return 'ｬ';
         case 45:
            char c113 = 'ｭ';
            return 'ｭ';
         case 46:
            char c112 = 'ｮ';
            return 'ｮ';
         case 47:
            char c111 = 'ｯ';
            return 'ｯ';
         case 48:
            char c110 = 'ｰ';
            return 'ｰ';
         case 49:
            char c109 = 'ｱ';
            return 'ｱ';
         case 50:
            char c108 = 'ｲ';
            return 'ｲ';
         case 51:
            char c107 = 'ｳ';
            return 'ｳ';
         case 52:
            char c106 = 'ｴ';
            return 'ｴ';
         case 53:
            char c105 = 'ｵ';
            return 'ｵ';
         case 54:
            char c104 = 'ｶ';
            return 'ｶ';
         case 55:
            char c103 = 'ｷ';
            return 'ｷ';
         case 56:
            char c102 = 'ｸ';
            return 'ｸ';
         case 57:
            char c101 = 'ｹ';
            return 'ｹ';
         case 58:
            char c100 = 'ｺ';
            return 'ｺ';
         case 59:
            char c99 = 'ｻ';
            return 'ｻ';
         case 60:
            char c98 = 'ｼ';
            return 'ｼ';
         case 61:
            char c97 = 'ｽ';
            return 'ｽ';
         case 62:
            char c96 = 'ｾ';
            return 'ｾ';
         case 63:
            char c95 = 'ｿ';
            return 'ｿ';
         case 64:
            char c94 = 'ﾀ';
            return 'ﾀ';
         case 65:
            char c93 = 'ﾁ';
            return 'ﾁ';
         case 66:
            char c92 = 'ﾂ';
            return 'ﾂ';
         case 67:
            char c91 = 'ﾃ';
            return 'ﾃ';
         case 68:
            char c90 = 'ﾄ';
            return 'ﾄ';
         case 69:
            char c89 = 'ﾅ';
            return 'ﾅ';
         case 70:
            char c88 = 'ﾆ';
            return 'ﾆ';
         case 71:
            char c87 = 'ﾇ';
            return 'ﾇ';
         case 72:
            char c86 = 'ﾈ';
            return 'ﾈ';
         case 73:
            char c85 = 'ﾉ';
            return 'ﾉ';
         case 74:
            char c84 = 'ﾊ';
            return 'ﾊ';
         case 75:
            char c83 = 'ﾋ';
            return 'ﾋ';
         case 76:
            char c82 = 'ﾌ';
            return 'ﾌ';
         case 77:
            char c81 = 'ﾍ';
            return 'ﾍ';
         case 78:
            char c80 = 'ﾎ';
            return 'ﾎ';
         case 79:
            char c79 = 'ﾏ';
            return 'ﾏ';
         case 80:
            char c78 = 'ﾐ';
            return 'ﾐ';
         case 81:
            char c77 = 'ﾑ';
            return 'ﾑ';
         case 82:
            char c76 = 'ﾒ';
            return 'ﾒ';
         case 83:
            char c75 = 'ﾓ';
            return 'ﾓ';
         case 84:
            char c74 = 'ﾔ';
            return 'ﾔ';
         case 85:
            char c73 = 'ﾕ';
            return 'ﾕ';
         case 86:
            char c72 = 'ﾖ';
            return 'ﾖ';
         case 87:
            char c71 = 'ﾗ';
            return 'ﾗ';
         case 88:
            char c70 = 'ﾘ';
            return 'ﾘ';
         case 89:
            char c69 = 'ﾙ';
            return 'ﾙ';
         case 90:
            char c68 = 'ﾚ';
            return 'ﾚ';
         case 91:
            char c67 = 'ﾛ';
            return 'ﾛ';
         case 92:
            char c66 = 'ﾜ';
            return 'ﾜ';
         case 93:
            char c65 = 'ﾝ';
            return 'ﾝ';
         case 94:
            char c64 = 'ﾞ';
            return 'ﾞ';
         case 95:
            char c63 = 'ﾟ';
            return 'ﾟ';
         case 96:
         case 97:
         case 98:
         case 99:
         case 100:
         case 101:
         case 102:
         case 103:
         case 104:
         case 105:
         case 106:
         case 107:
         case 108:
         case 109:
         case 110:
         case 111:
         case 112:
         case 113:
         case 114:
         case 115:
         case 116:
         case 117:
         case 118:
         case 119:
         case 120:
         case 121:
         case 122:
         case 123:
         case 124:
         case 125:
         case 126:
         case 127:
         case 128:
         case 129:
         case 130:
         case 131:
         case 132:
         case 133:
         case 134:
         case 135:
         case 136:
         case 137:
         case 138:
         case 139:
         case 140:
         case 141:
         case 142:
         case 143:
         case 144:
         case 145:
         case 146:
         case 147:
         case 148:
         case 149:
         case 150:
         case 151:
         case 152:
         case 153:
         case 154:
         case 155:
         case 156:
         case 157:
         case 158:
         case 159:
         case 160:
         default:
            short short1 = 12539;
            return '・';
         case 161:
            char c62 = '｡';
            return '｡';
         case 162:
            char c61 = '｢';
            return '｢';
         case 163:
            char c60 = '｣';
            return '｣';
         case 164:
            char c59 = '､';
            return '､';
         case 165:
            char c58 = '･';
            return '･';
         case 166:
            char c57 = 'ｦ';
            return 'ｦ';
         case 167:
            char c56 = 'ｧ';
            return 'ｧ';
         case 168:
            char c55 = 'ｨ';
            return 'ｨ';
         case 169:
            char c54 = 'ｩ';
            return 'ｩ';
         case 170:
            char c53 = 'ｪ';
            return 'ｪ';
         case 171:
            char c52 = 'ｫ';
            return 'ｫ';
         case 172:
            char c51 = 'ｬ';
            return 'ｬ';
         case 173:
            char c50 = 'ｭ';
            return 'ｭ';
         case 174:
            char c49 = 'ｮ';
            return 'ｮ';
         case 175:
            char c48 = 'ｯ';
            return 'ｯ';
         case 176:
            char c47 = 'ｰ';
            return 'ｰ';
         case 177:
            char c46 = 'ｱ';
            return 'ｱ';
         case 178:
            char c45 = 'ｲ';
            return 'ｲ';
         case 179:
            char c44 = 'ｳ';
            return 'ｳ';
         case 180:
            char c43 = 'ｴ';
            return 'ｴ';
         case 181:
            char c42 = 'ｵ';
            return 'ｵ';
         case 182:
            char c41 = 'ｶ';
            return 'ｶ';
         case 183:
            char c40 = 'ｷ';
            return 'ｷ';
         case 184:
            char c39 = 'ｸ';
            return 'ｸ';
         case 185:
            char c38 = 'ｹ';
            return 'ｹ';
         case 186:
            char c37 = 'ｺ';
            return 'ｺ';
         case 187:
            char c36 = 'ｻ';
            return 'ｻ';
         case 188:
            char c35 = 'ｼ';
            return 'ｼ';
         case 189:
            char c34 = 'ｽ';
            return 'ｽ';
         case 190:
            char c33 = 'ｾ';
            return 'ｾ';
         case 191:
            char c32 = 'ｿ';
            return 'ｿ';
         case 192:
            char c31 = 'ﾀ';
            return 'ﾀ';
         case 193:
            char c30 = 'ﾁ';
            return 'ﾁ';
         case 194:
            char c29 = 'ﾂ';
            return 'ﾂ';
         case 195:
            char c28 = 'ﾃ';
            return 'ﾃ';
         case 196:
            char c27 = 'ﾄ';
            return 'ﾄ';
         case 197:
            char c26 = 'ﾅ';
            return 'ﾅ';
         case 198:
            char c25 = 'ﾆ';
            return 'ﾆ';
         case 199:
            char c24 = 'ﾇ';
            return 'ﾇ';
         case 200:
            char c23 = 'ﾈ';
            return 'ﾈ';
         case 201:
            char c22 = 'ﾉ';
            return 'ﾉ';
         case 202:
            char c21 = 'ﾊ';
            return 'ﾊ';
         case 203:
            char c20 = 'ﾋ';
            return 'ﾋ';
         case 204:
            char c19 = 'ﾌ';
            return 'ﾌ';
         case 205:
            char c18 = 'ﾍ';
            return 'ﾍ';
         case 206:
            char c17 = 'ﾎ';
            return 'ﾎ';
         case 207:
            char c16 = 'ﾏ';
            return 'ﾏ';
         case 208:
            char c15 = 'ﾐ';
            return 'ﾐ';
         case 209:
            char c14 = 'ﾑ';
            return 'ﾑ';
         case 210:
            char c13 = 'ﾒ';
            return 'ﾒ';
         case 211:
            char c12 = 'ﾓ';
            return 'ﾓ';
         case 212:
            char c11 = 'ﾔ';
            return 'ﾔ';
         case 213:
            char c10 = 'ﾕ';
            return 'ﾕ';
         case 214:
            char c9 = 'ﾖ';
            return 'ﾖ';
         case 215:
            char c8 = 'ﾗ';
            return 'ﾗ';
         case 216:
            char c7 = 'ﾘ';
            return 'ﾘ';
         case 217:
            char c6 = 'ﾙ';
            return 'ﾙ';
         case 218:
            char c5 = 'ﾚ';
            return 'ﾚ';
         case 219:
            char c4 = 'ﾛ';
            return 'ﾛ';
         case 220:
            char c3 = 'ﾜ';
            return 'ﾜ';
         case 221:
            char c2 = 'ﾝ';
            return 'ﾝ';
         case 222:
            char c1 = 'ﾞ';
            return 'ﾞ';
         case 223:
            char c0 = 'ﾟ';
            return 'ﾟ';
      }
   }

   public char spr_u2507__u215B_/* $VF was: spr┇⅛ */(byte i, byte j) {
      int k = (i & 0xFF) << 8 | j & 0xFF;
      return (char)this.spr_u2020_.spr_u2042_[k];
   }

   @Override
   public int spr_u2509__u2019_/* $VF was: spr┉’ */(byte[] abyte, int i, int j) {
      return this.spr_u2538__u2019_/* $VF was: spr┸’ */(abyte, i, j, false);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      super.spr_u2504_/* $VF was: spr┄ */();
      byte[] abyte = new byte[3];
      boolean flag1 = true;
      this.spr_u2018_ = abyte;
      char[] achar = new char[3];
      boolean flag = true;
      this.spr_u203C_ = achar;
      this.spr_u201D_ = 0;
      this.spr_u2026_ = false;
      this.spr_u2031_ = sprxbda.spr_u2026_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public int spr_u2533__u215C_(byte[] arg0, int arg1, int arg2, char[] arg3, int arg4, boolean arg5) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.SaveToHtmlOption.spr_u2156__u201C_((java.lang.String)(("\r\u0016\u001b\n\u001c"))))));
         throw recoveredValue3;
      }
      if (!(arg3 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue7 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprtno.spr_u2156__u201C_((java.lang.String)(("q\"s8a"))))));
         throw recoveredValue7;
      }
      if (arg1 < 0) {
         com.spire.presentation.packages.sprawja recoveredValue11 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.SaveToHtmlOption.spr_u2156__u201C_((java.lang.String)(("\r\u0016\u001b\n&\u0001\u000b\n\u0017"))))));
         throw recoveredValue11;
      } else {
         int recoveredValue12 = arg0.length;
         if (!(arg1 <= recoveredValue12)) {
            com.spire.presentation.packages.sprawja recoveredValue16 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.SaveToHtmlOption.spr_u2156__u201C_((java.lang.String)(("\r\u0016\u001b\n&\u0001\u000b\n\u0017"))))));
            throw recoveredValue16;
         }
         if (arg2 < 0) {
            com.spire.presentation.packages.sprawja recoveredValue20 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprtno.spr_u2156__u201C_((java.lang.String)(("p3f/Q%g$f"))))));
            throw recoveredValue20;
         } else {
            int recoveredValue21 = (arg1 + arg2);
            int recoveredValue22 = arg0.length;
            if (!(recoveredValue21 <= recoveredValue22)) {
               com.spire.presentation.packages.sprawja recoveredValue26 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprtno.spr_u2156__u201C_((java.lang.String)(("p3f/Q%g$f"))))));
               throw recoveredValue26;
            }
            if (arg4 < 0) {
               com.spire.presentation.packages.sprawja recoveredValue30 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.SaveToHtmlOption.spr_u2156__u201C_((java.lang.String)(("\f\u0007\u000e\u001d&\u0001\u000b\n\u0017"))))));
               throw recoveredValue30;
            } else {
               int recoveredValue31 = arg3.length;
               if (!(arg4 <= recoveredValue31)) {
                  com.spire.presentation.packages.sprawja recoveredValue35 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.SaveToHtmlOption.spr_u2156__u201C_((java.lang.String)(("\f\u0007\u000e\u001d&\u0001\u000b\n\u0017"))))));
                  throw recoveredValue35;
               }
               int recoveredValue36 = 0;
               int recoveredValue37 = arg4;
               boolean[] recoveredValue38 = new boolean[1];
               recoveredValue38[0] = ((0 & 1) != 0);
               boolean[] recoveredValue39 = recoveredValue38;
               com.spire.presentation.packages.sprxbda[] recoveredValue40 = new com.spire.presentation.packages.sprxbda[1];
               com.spire.presentation.packages.sprxbda recoveredValue41 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2031_;
               ((java.lang.Object[])(recoveredValue40))[0] = recoveredValue41;
               com.spire.presentation.packages.sprxbda[] recoveredValue42 = recoveredValue40;
               int recoveredValue44 = (int)(arg1);
               int recoveredValue45 = (int)(arg2);
               int recoveredValue46 = (int)(arg4);
               int recoveredValue47 = (int)(recoveredValue36);
               int recoveredValue429;
               int recoveredValue430;
               int recoveredValue431;
               int recoveredValue432;
               loopExitrecoveredValue43: {
         looprecoveredValue48: while (true) {
                  int recoveredValue49 = (int)(recoveredValue44);
                  int recoveredValue50 = (int)(recoveredValue45);
                  int recoveredValue51 = (int)(recoveredValue46);
                  int recoveredValue52 = (int)(recoveredValue47);
                  int recoveredValue53 = (int)(recoveredValue45);
                  looprecoveredValue54: while (true) {
                     int recoveredValue55 = recoveredValue50 + (-1);
                     if (recoveredValue53 <= 0) {
                        recoveredValue429 = (int)(recoveredValue49);
         recoveredValue430 = (int)(recoveredValue55);
         recoveredValue431 = (int)(recoveredValue51);
         recoveredValue432 = (int)(recoveredValue52);
                        break loopExitrecoveredValue43;
                     } else {
                        byte recoveredValue57 = arg0[recoveredValue49];
                        byte recoveredValue58 = recoveredValue57;
                        int recoveredValue59 = recoveredValue49 + (1);
                        byte[] recoveredValue60 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_;
                        int recoveredValue61 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_;
                        boolean recoveredValue62 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u250D__u215C_((byte[])(recoveredValue60), (int)(recoveredValue61), (byte)(recoveredValue58), (boolean[])(recoveredValue39), (com.spire.presentation.packages.sprxbda[])(recoveredValue42));
                        if ((recoveredValue62 ? 1 : 0) == 0) {
                           int recoveredValue63 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_;
                           int recoveredValue104;
                           joinrecoveredValue64: {
                     if (recoveredValue63 != 3) {
                              recoveredValue104 = (int)(recoveredValue51);
                              break joinrecoveredValue64;
                           } else {
                              boolean recoveredValue66 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2026_;
                              joinrecoveredValue67: {
                        if ((recoveredValue66 ? 1 : 0) != 0) {
                                 
                                 break joinrecoveredValue67;
                              } else {
                                 com.spire.presentation.packages.sprxbda recoveredValue69 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2031_;
                                 com.spire.presentation.packages.sprxbda recoveredValue70 = com.spire.presentation.packages.sprxbda.spr_u2026_;
                                 if (((java.lang.Object)(recoveredValue69)) == ((java.lang.Object)(recoveredValue70))) {
                                    
                                    break joinrecoveredValue67;
                                 } else {
                                    com.spire.presentation.packages.sprxbda recoveredValue72 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2031_;
                                    com.spire.presentation.packages.sprxbda recoveredValue73 = com.spire.presentation.packages.sprxbda.spr_u203C_;
                                    if (((java.lang.Object)(recoveredValue72)) != ((java.lang.Object)(recoveredValue73))) {
                                       byte[] recoveredValue74 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_;
                                       int recoveredValue75 = recoveredValue51 + (1);
                                       byte recoveredValue76 = recoveredValue74[0];
                                       byte[] recoveredValue77 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_;
                                       byte recoveredValue78 = recoveredValue77[1];
                                       char recoveredValue79 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2507__u215B_((byte)(recoveredValue76), (byte)(recoveredValue78));
                                       arg3[recoveredValue51] = recoveredValue79;
                                       byte[] recoveredValue80 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_;
                                       int recoveredValue81 = recoveredValue75 + (1);
                                       byte recoveredValue82 = recoveredValue80[2];
                                       char recoveredValue83 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2507__u215B_((byte)(recoveredValue82), (byte)(recoveredValue58));
                                       arg3[recoveredValue75] = recoveredValue83;
                                       byte[] recoveredValue84 = new byte[3];
                                       ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_ = recoveredValue84;
                                       char[] recoveredValue85 = new char[3];
                                       ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_ = recoveredValue85;
                                       ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_ = 0;
                                       int recoveredValue86 = (int)(recoveredValue59);
                                       int recoveredValue87 = (int)(recoveredValue55);
                                       int recoveredValue88 = (int)(recoveredValue81);
                                       int recoveredValue89 = (int)(recoveredValue52);
                                       int recoveredValue90 = (int)(recoveredValue55);
                                       recoveredValue49 = recoveredValue86;
                                       recoveredValue50 = recoveredValue87;
                                       recoveredValue51 = recoveredValue88;
                                       recoveredValue52 = recoveredValue89;
                                       recoveredValue53 = recoveredValue90;
                                       continue looprecoveredValue54;
                                    } else {
                                       
                                       break joinrecoveredValue67;
                                    }
                                 }
                              }
                              }
                              char[] recoveredValue92 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                              int recoveredValue93 = recoveredValue51 + (1);
                              char recoveredValue94 = recoveredValue92[0];
                              arg3[recoveredValue51] = recoveredValue94;
                              char[] recoveredValue95 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                              int recoveredValue96 = recoveredValue93 + (1);
                              char recoveredValue97 = recoveredValue95[1];
                              arg3[recoveredValue93] = recoveredValue97;
                              char[] recoveredValue98 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                              int recoveredValue99 = recoveredValue96 + (1);
                              char recoveredValue100 = recoveredValue98[2];
                              arg3[recoveredValue96] = recoveredValue100;
                              byte[] recoveredValue101 = new byte[3];
                              ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_ = recoveredValue101;
                              char[] recoveredValue102 = new char[3];
                              ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_ = recoveredValue102;
                              ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_ = 0;
                              recoveredValue104 = (int)(recoveredValue99);
                              break joinrecoveredValue64;
                           }
                           }
                           int recoveredValue105 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_;
                           int recoveredValue146;
                           joinrecoveredValue106: {
                     if (recoveredValue105 != 2) {
                              recoveredValue146 = (int)(recoveredValue104);
                              break joinrecoveredValue106;
                           } else {
                              boolean recoveredValue108 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2026_;
                              if ((recoveredValue108 ? 1 : 0) != 0) {
                                 char[] recoveredValue109 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                                 int recoveredValue110 = recoveredValue104 + (1);
                                 char recoveredValue111 = recoveredValue109[0];
                                 arg3[recoveredValue104] = recoveredValue111;
                                 char[] recoveredValue112 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                                 int recoveredValue113 = recoveredValue110 + (1);
                                 char recoveredValue114 = recoveredValue112[1];
                                 arg3[recoveredValue110] = recoveredValue114;
                                 byte[] recoveredValue115 = new byte[3];
                                 ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_ = recoveredValue115;
                                 char[] recoveredValue116 = new char[3];
                                 ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_ = recoveredValue116;
                                 ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_ = 0;
                                 recoveredValue146 = (int)(recoveredValue113);
                                 break joinrecoveredValue106;
                              } else {
                                 com.spire.presentation.packages.sprxbda recoveredValue118 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2031_;
                                 com.spire.presentation.packages.sprxbda recoveredValue119 = com.spire.presentation.packages.sprxbda.spr_u2026_;
                                 if (((java.lang.Object)(recoveredValue118)) == ((java.lang.Object)(recoveredValue119))) {
                                    char[] recoveredValue120 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                                    int recoveredValue121 = recoveredValue104 + (1);
                                    char recoveredValue122 = recoveredValue120[0];
                                    arg3[recoveredValue104] = recoveredValue122;
                                    char[] recoveredValue123 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                                    int recoveredValue124 = recoveredValue121 + (1);
                                    char recoveredValue125 = recoveredValue123[1];
                                    arg3[recoveredValue121] = recoveredValue125;
                                    byte[] recoveredValue126 = new byte[3];
                                    ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_ = recoveredValue126;
                                    char[] recoveredValue127 = new char[3];
                                    ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_ = recoveredValue127;
                                    ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_ = 0;
                                    recoveredValue146 = (int)(recoveredValue124);
                                    break joinrecoveredValue106;
                                 } else {
                                    com.spire.presentation.packages.sprxbda recoveredValue129 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2031_;
                                    com.spire.presentation.packages.sprxbda recoveredValue130 = com.spire.presentation.packages.sprxbda.spr_u203C_;
                                    if (((java.lang.Object)(recoveredValue129)) != ((java.lang.Object)(recoveredValue130))) {
                                       char[] recoveredValue131 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                                       int recoveredValue132 = recoveredValue104 + (1);
                                       char recoveredValue133 = recoveredValue131[0];
                                       arg3[recoveredValue104] = recoveredValue133;
                                       byte[] recoveredValue134 = new byte[3];
                                       ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_ = recoveredValue134;
                                       char[] recoveredValue135 = new char[3];
                                       ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_ = recoveredValue135;
                                       ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_ = 0;
                                       recoveredValue146 = (int)(recoveredValue132);
                                       break joinrecoveredValue106;
                                    } else {
                                       char[] recoveredValue137 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                                       int recoveredValue138 = recoveredValue104 + (1);
                                       char recoveredValue139 = recoveredValue137[0];
                                       arg3[recoveredValue104] = recoveredValue139;
                                       char[] recoveredValue140 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                                       int recoveredValue141 = recoveredValue138 + (1);
                                       char recoveredValue142 = recoveredValue140[1];
                                       arg3[recoveredValue138] = recoveredValue142;
                                       byte[] recoveredValue143 = new byte[3];
                                       ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_ = recoveredValue143;
                                       char[] recoveredValue144 = new char[3];
                                       ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_ = recoveredValue144;
                                       ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_ = 0;
                                       recoveredValue146 = (int)(recoveredValue141);
                                       break joinrecoveredValue106;
                                    }
                                 }
                              }
                           }
                           }
                           int recoveredValue147 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_;
                           int recoveredValue201;
                           joinrecoveredValue148: {
                     if (recoveredValue147 != 1) {
                              recoveredValue201 = (int)(recoveredValue146);
                              break joinrecoveredValue148;
                           } else {
                              boolean recoveredValue150 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2026_;
                              if ((recoveredValue150 ? 1 : 0) != 0) {
                                 char[] recoveredValue151 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                                 int recoveredValue152 = recoveredValue146 + (1);
                                 char recoveredValue153 = recoveredValue151[0];
                                 arg3[recoveredValue146] = recoveredValue153;
                                 byte[] recoveredValue154 = new byte[3];
                                 ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_ = recoveredValue154;
                                 char[] recoveredValue155 = new char[3];
                                 ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_ = recoveredValue155;
                                 ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_ = 0;
                                 recoveredValue201 = (int)(recoveredValue152);
                                 break joinrecoveredValue148;
                              } else {
                                 com.spire.presentation.packages.sprxbda recoveredValue157 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2031_;
                                 com.spire.presentation.packages.sprxbda recoveredValue158 = com.spire.presentation.packages.sprxbda.spr_u2026_;
                                 if (((java.lang.Object)(recoveredValue157)) == ((java.lang.Object)(recoveredValue158))) {
                                    char[] recoveredValue159 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                                    int recoveredValue160 = recoveredValue146 + (1);
                                    char recoveredValue161 = recoveredValue159[0];
                                    arg3[recoveredValue146] = recoveredValue161;
                                    byte[] recoveredValue162 = new byte[3];
                                    ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_ = recoveredValue162;
                                    char[] recoveredValue163 = new char[3];
                                    ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_ = recoveredValue163;
                                    ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_ = 0;
                                    recoveredValue201 = (int)(recoveredValue160);
                                    break joinrecoveredValue148;
                                 } else {
                                    com.spire.presentation.packages.sprxbda recoveredValue165 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2031_;
                                    com.spire.presentation.packages.sprxbda recoveredValue166 = com.spire.presentation.packages.sprxbda.spr_u203C_;
                                    if (((java.lang.Object)(recoveredValue165)) != ((java.lang.Object)(recoveredValue166))) {
                                       if (recoveredValue58 != 27) {
                                          byte[] recoveredValue167 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_;
                                          int recoveredValue168 = recoveredValue146 + (1);
                                          byte recoveredValue169 = recoveredValue167[0];
                                          char recoveredValue170 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2507__u215B_((byte)(recoveredValue169), (byte)(recoveredValue58));
                                          arg3[recoveredValue146] = recoveredValue170;
                                          char[] recoveredValue171 = new char[3];
                                          ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_ = recoveredValue171;
                                          byte[] recoveredValue172 = new byte[3];
                                          ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_ = recoveredValue172;
                                          ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_ = 0;
                                          int recoveredValue173 = (int)(recoveredValue59);
                                          int recoveredValue174 = (int)(recoveredValue55);
                                          int recoveredValue175 = (int)(recoveredValue168);
                                          int recoveredValue176 = (int)(recoveredValue52);
                                          int recoveredValue177 = (int)(recoveredValue55);
                                          recoveredValue49 = recoveredValue173;
                                          recoveredValue50 = recoveredValue174;
                                          recoveredValue51 = recoveredValue175;
                                          recoveredValue52 = recoveredValue176;
                                          recoveredValue53 = recoveredValue177;
                                          continue looprecoveredValue54;
                                       } else {
                                          byte[] recoveredValue178 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_;
                                          byte recoveredValue179 = recoveredValue178[0];
                                          if (recoveredValue179 != 27) {
                                             byte[] recoveredValue180 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_;
                                             int recoveredValue181 = recoveredValue146 + (1);
                                             byte recoveredValue182 = recoveredValue180[0];
                                             char recoveredValue183 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2507__u215B_((byte)(recoveredValue182), (byte)(recoveredValue58));
                                             arg3[recoveredValue146] = recoveredValue183;
                                             char[] recoveredValue184 = new char[3];
                                             ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_ = recoveredValue184;
                                             byte[] recoveredValue185 = new byte[3];
                                             ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_ = recoveredValue185;
                                             ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_ = 0;
                                             int recoveredValue186 = (int)(recoveredValue59);
                                             int recoveredValue187 = (int)(recoveredValue55);
                                             int recoveredValue188 = (int)(recoveredValue181);
                                             int recoveredValue189 = (int)(recoveredValue52);
                                             int recoveredValue190 = (int)(recoveredValue55);
                                             recoveredValue49 = recoveredValue186;
                                             recoveredValue50 = recoveredValue187;
                                             recoveredValue51 = recoveredValue188;
                                             recoveredValue52 = recoveredValue189;
                                             recoveredValue53 = recoveredValue190;
                                             continue looprecoveredValue54;
                                          } else {
                                             char[] recoveredValue191 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                                             int recoveredValue192 = recoveredValue146 + (1);
                                             char recoveredValue193 = recoveredValue191[0];
                                             arg3[recoveredValue146] = recoveredValue193;
                                             recoveredValue201 = (int)(recoveredValue192);
                                             break joinrecoveredValue148;
                                          }
                                       }
                                    } else {
                                       char[] recoveredValue195 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                                       int recoveredValue196 = recoveredValue146 + (1);
                                       char recoveredValue197 = recoveredValue195[0];
                                       arg3[recoveredValue146] = recoveredValue197;
                                       byte[] recoveredValue198 = new byte[3];
                                       ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_ = recoveredValue198;
                                       char[] recoveredValue199 = new char[3];
                                       ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_ = recoveredValue199;
                                       ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_ = 0;
                                       recoveredValue201 = (int)(recoveredValue196);
                                       break joinrecoveredValue148;
                                    }
                                 }
                              }
                           }
                           }
                           int recoveredValue202 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_;
                           if (recoveredValue202 != 0) {
                              int recoveredValue203 = (int)(recoveredValue59);
                              int recoveredValue204 = (int)(recoveredValue55);
                              int recoveredValue205 = (int)(recoveredValue201);
                              int recoveredValue206 = (int)(recoveredValue52);
                              recoveredValue44 = recoveredValue203;
                              recoveredValue45 = recoveredValue204;
                              recoveredValue46 = recoveredValue205;
                              recoveredValue47 = recoveredValue206;
                              continue looprecoveredValue48;
                           } else {
                              int recoveredValue207 = (recoveredValue58 & 255);
                              if (recoveredValue207 == 14) {
                                 if (recoveredValue52 != 0) {
                                    int recoveredValue208 = (int)(recoveredValue59);
                                    int recoveredValue209 = (int)(recoveredValue55);
                                    int recoveredValue210 = (int)(recoveredValue201);
                                    int recoveredValue211 = (int)(recoveredValue52);
                                    recoveredValue44 = recoveredValue208;
                                    recoveredValue45 = recoveredValue209;
                                    recoveredValue46 = recoveredValue210;
                                    recoveredValue47 = recoveredValue211;
                                    continue looprecoveredValue48;
                                 } else {
                                    boolean recoveredValue212 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2026_;
                                    int recoveredValue219;
                                    joinrecoveredValue213: {
                              if ((recoveredValue212 ? 1 : 0) == 0) {
                                       recoveredValue219 = (int)(recoveredValue52);
                                       break joinrecoveredValue213;
                                    } else {
                                       int recoveredValue215 = (recoveredValue58 & 255);
                                       if (recoveredValue215 != 14) {
                                          recoveredValue219 = (int)(recoveredValue52);
                                          break joinrecoveredValue213;
                                       } else {
                                          int recoveredValue217 = 1;
                                          recoveredValue219 = (int)(recoveredValue217);
                                          break joinrecoveredValue213;
                                       }
                                    }
                                    }
                                    int recoveredValue220 = (recoveredValue58 & 255);
                                    int recoveredValue224;
                                    joinrecoveredValue221: {
                              if (recoveredValue220 != 14) {
                                       recoveredValue224 = (int)(0);
                                       break joinrecoveredValue221;
                                    } else {
                                       recoveredValue224 = (int)(1);
                                       break joinrecoveredValue221;
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprhjda)(this)).spr_u2026_ = ((recoveredValue224 & 1) != 0);
                                    int recoveredValue225 = (int)(recoveredValue59);
                                    int recoveredValue226 = (int)(recoveredValue55);
                                    int recoveredValue227 = (int)(recoveredValue201);
                                    int recoveredValue228 = (int)(recoveredValue219);
                                    int recoveredValue229 = (int)(recoveredValue55);
                                    recoveredValue49 = recoveredValue225;
                                    recoveredValue50 = recoveredValue226;
                                    recoveredValue51 = recoveredValue227;
                                    recoveredValue52 = recoveredValue228;
                                    recoveredValue53 = recoveredValue229;
                                    continue looprecoveredValue54;
                                 }
                              } else {
                                 int recoveredValue230 = (recoveredValue58 & 255);
                                 if (recoveredValue230 != 15) {
                                    if (recoveredValue58 != 27) {
                                       boolean recoveredValue231 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2026_;
                                       if ((recoveredValue231 ? 1 : 0) == 0) {
                                          int[] recoveredValue232 = com.spire.presentation.packages.sprjzca.spr_u2031_;
                                          com.spire.presentation.packages.sprxbda recoveredValue233 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2031_;
                                          int recoveredValue234 = ((com.spire.presentation.packages.sprxbda)(recoveredValue233)).ordinal();
                                          int recoveredValue235 = recoveredValue232[recoveredValue234];
                                          switch ((int)(recoveredValue235)) {
                                             case 1: {
                                             int recoveredValue236 = (int)(recoveredValue201);
                                             char[] recoveredValue237 = (char[])(arg3);
                                             looprecoveredValue238: while (true) {
                                                if (0 != 0) {
                                                   int recoveredValue239 = (int)(recoveredValue236);
                                                   char[] recoveredValue240 = (char[])(recoveredValue237);
                                                   recoveredValue236 = recoveredValue239;
                                                   recoveredValue237 = recoveredValue240;
                                                   continue looprecoveredValue238;
                                                } else {
                                                   char recoveredValue241 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u251B__u215C_((byte)(recoveredValue58));
                                                   int recoveredValue242 = recoveredValue236 + (1);
                                                   recoveredValue237[recoveredValue236] = recoveredValue241;
                                                   int recoveredValue243 = (int)(recoveredValue59);
                                                   int recoveredValue244 = (int)(recoveredValue55);
                                                   int recoveredValue245 = (int)(recoveredValue242);
                                                   int recoveredValue246 = (int)(recoveredValue52);
                                                   recoveredValue44 = recoveredValue243;
                                                   recoveredValue45 = recoveredValue244;
                                                   recoveredValue46 = recoveredValue245;
                                                   recoveredValue47 = recoveredValue246;
                                                   continue looprecoveredValue48;
                                                }
                                             }
                                             }
                                             case 2: {
                                             byte[] recoveredValue247 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_;
                                             int recoveredValue248 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_;
                                             int recoveredValue249 = (recoveredValue248 + 1);
                                             ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_ = recoveredValue249;
                                             recoveredValue247[recoveredValue248] = recoveredValue58;
                                             char[] recoveredValue250 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                                             char recoveredValue251 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2507__u215B_((byte)((byte)(0)), (byte)(recoveredValue58));
                                             recoveredValue250[0] = recoveredValue251;
                                             int recoveredValue252 = (int)(recoveredValue59);
                                             int recoveredValue253 = (int)(recoveredValue55);
                                             int recoveredValue254 = (int)(recoveredValue201);
                                             int recoveredValue255 = (int)(recoveredValue52);
                                             recoveredValue44 = recoveredValue252;
                                             recoveredValue45 = recoveredValue253;
                                             recoveredValue46 = recoveredValue254;
                                             recoveredValue47 = recoveredValue255;
                                             continue looprecoveredValue48;
                                             }
                                             case 3: {
                                             char recoveredValue256 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u250B__u215C_((byte)(recoveredValue58));
                                             int recoveredValue257 = recoveredValue201 + (1);
                                             arg3[recoveredValue201] = recoveredValue256;
                                             int recoveredValue258 = (int)(recoveredValue59);
                                             int recoveredValue259 = (int)(recoveredValue55);
                                             int recoveredValue260 = (int)(recoveredValue257);
                                             int recoveredValue261 = (int)(recoveredValue52);
                                             recoveredValue44 = recoveredValue258;
                                             recoveredValue45 = recoveredValue259;
                                             recoveredValue46 = recoveredValue260;
                                             recoveredValue47 = recoveredValue261;
                                             continue looprecoveredValue48;
                                             }
                                             default: {
                                             int recoveredValue262 = (int)(recoveredValue59);
                                             int recoveredValue263 = (int)(recoveredValue55);
                                             int recoveredValue264 = (int)(recoveredValue201);
                                             int recoveredValue265 = (int)(recoveredValue52);
                                             recoveredValue44 = recoveredValue262;
                                             recoveredValue45 = recoveredValue263;
                                             recoveredValue46 = recoveredValue264;
                                             recoveredValue47 = recoveredValue265;
                                             continue looprecoveredValue48;
                                             }
                                          }
                                       } else {
                                          char recoveredValue266 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u250B__u215C_((byte)(recoveredValue58));
                                          int recoveredValue267 = recoveredValue201 + (1);
                                          arg3[recoveredValue201] = recoveredValue266;
                                          int recoveredValue268 = (int)(recoveredValue59);
                                          int recoveredValue269 = (int)(recoveredValue55);
                                          int recoveredValue270 = (int)(recoveredValue267);
                                          int recoveredValue271 = (int)(recoveredValue52);
                                          recoveredValue44 = recoveredValue268;
                                          recoveredValue45 = recoveredValue269;
                                          recoveredValue46 = recoveredValue270;
                                          recoveredValue47 = recoveredValue271;
                                          continue looprecoveredValue48;
                                       }
                                    } else {
                                       byte[] recoveredValue272 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_;
                                       int recoveredValue273 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_;
                                       int recoveredValue274 = (recoveredValue273 + 1);
                                       ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_ = recoveredValue274;
                                       recoveredValue272[recoveredValue273] = recoveredValue58;
                                       boolean recoveredValue275 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2026_;
                                       if ((recoveredValue275 ? 1 : 0) == 0) {
                                          int[] recoveredValue276 = com.spire.presentation.packages.sprjzca.spr_u2031_;
                                          com.spire.presentation.packages.sprxbda recoveredValue277 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2031_;
                                          int recoveredValue278 = ((com.spire.presentation.packages.sprxbda)(recoveredValue277)).ordinal();
                                          int recoveredValue279 = recoveredValue276[recoveredValue278];
                                          switch ((int)(recoveredValue279)) {
                                             case 1: {
                                             com.spire.presentation.packages.sprhjda recoveredValue280 = (com.spire.presentation.packages.sprhjda)(this);
                                             looprecoveredValue281: while (true) {
                                                if (0 != 0) {
                                                   com.spire.presentation.packages.sprhjda recoveredValue282 = (com.spire.presentation.packages.sprhjda)(recoveredValue280);
                                                   recoveredValue280 = recoveredValue282;
                                                   continue looprecoveredValue281;
                                                } else {
                                                   char[] recoveredValue283 = ((com.spire.presentation.packages.sprhjda)(recoveredValue280)).spr_u203C_;
                                                   char recoveredValue284 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u251B__u215C_((byte)(recoveredValue58));
                                                   recoveredValue283[0] = recoveredValue284;
                                                   int recoveredValue285 = (int)(recoveredValue59);
                                                   int recoveredValue286 = (int)(recoveredValue55);
                                                   int recoveredValue287 = (int)(recoveredValue201);
                                                   int recoveredValue288 = (int)(recoveredValue52);
                                                   recoveredValue44 = recoveredValue285;
                                                   recoveredValue45 = recoveredValue286;
                                                   recoveredValue46 = recoveredValue287;
                                                   recoveredValue47 = recoveredValue288;
                                                   continue looprecoveredValue48;
                                                }
                                             }
                                             }
                                             case 2: {
                                             char[] recoveredValue289 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                                             char recoveredValue290 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2507__u215B_((byte)((byte)(0)), (byte)(recoveredValue58));
                                             recoveredValue289[0] = recoveredValue290;
                                             int recoveredValue291 = (int)(recoveredValue59);
                                             int recoveredValue292 = (int)(recoveredValue55);
                                             int recoveredValue293 = (int)(recoveredValue201);
                                             int recoveredValue294 = (int)(recoveredValue52);
                                             recoveredValue44 = recoveredValue291;
                                             recoveredValue45 = recoveredValue292;
                                             recoveredValue46 = recoveredValue293;
                                             recoveredValue47 = recoveredValue294;
                                             continue looprecoveredValue48;
                                             }
                                             case 3: {
                                             char[] recoveredValue295 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                                             char recoveredValue296 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u250B__u215C_((byte)(recoveredValue58));
                                             recoveredValue295[0] = recoveredValue296;
                                             int recoveredValue297 = (int)(recoveredValue59);
                                             int recoveredValue298 = (int)(recoveredValue55);
                                             int recoveredValue299 = (int)(recoveredValue201);
                                             int recoveredValue300 = (int)(recoveredValue52);
                                             recoveredValue44 = recoveredValue297;
                                             recoveredValue45 = recoveredValue298;
                                             recoveredValue46 = recoveredValue299;
                                             recoveredValue47 = recoveredValue300;
                                             continue looprecoveredValue48;
                                             }
                                             default: {
                                             int recoveredValue301 = (int)(recoveredValue59);
                                             int recoveredValue302 = (int)(recoveredValue55);
                                             int recoveredValue303 = (int)(recoveredValue201);
                                             int recoveredValue304 = (int)(recoveredValue52);
                                             recoveredValue44 = recoveredValue301;
                                             recoveredValue45 = recoveredValue302;
                                             recoveredValue46 = recoveredValue303;
                                             recoveredValue47 = recoveredValue304;
                                             continue looprecoveredValue48;
                                             }
                                          }
                                       } else {
                                          char[] recoveredValue305 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                                          char recoveredValue306 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u250B__u215C_((byte)(recoveredValue58));
                                          recoveredValue305[0] = recoveredValue306;
                                          int recoveredValue307 = (int)(recoveredValue59);
                                          int recoveredValue308 = (int)(recoveredValue55);
                                          int recoveredValue309 = (int)(recoveredValue201);
                                          int recoveredValue310 = (int)(recoveredValue52);
                                          recoveredValue44 = recoveredValue307;
                                          recoveredValue45 = recoveredValue308;
                                          recoveredValue46 = recoveredValue309;
                                          recoveredValue47 = recoveredValue310;
                                          continue looprecoveredValue48;
                                       }
                                    }
                                 } else {
                                    if (recoveredValue52 != 0) {
                                       int recoveredValue311 = (int)(recoveredValue59);
                                       int recoveredValue312 = (int)(recoveredValue55);
                                       int recoveredValue313 = (int)(recoveredValue201);
                                       int recoveredValue314 = (int)(recoveredValue52);
                                       recoveredValue44 = recoveredValue311;
                                       recoveredValue45 = recoveredValue312;
                                       recoveredValue46 = recoveredValue313;
                                       recoveredValue47 = recoveredValue314;
                                       continue looprecoveredValue48;
                                    } else {
                                       boolean recoveredValue315 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2026_;
                                       int recoveredValue322;
                                       joinrecoveredValue316: {
                                 if ((recoveredValue315 ? 1 : 0) == 0) {
                                          recoveredValue322 = (int)(recoveredValue52);
                                          break joinrecoveredValue316;
                                       } else {
                                          int recoveredValue318 = (recoveredValue58 & 255);
                                          if (recoveredValue318 != 14) {
                                             recoveredValue322 = (int)(recoveredValue52);
                                             break joinrecoveredValue316;
                                          } else {
                                             int recoveredValue320 = 1;
                                             recoveredValue322 = (int)(recoveredValue320);
                                             break joinrecoveredValue316;
                                          }
                                       }
                                       }
                                       int recoveredValue323 = (recoveredValue58 & 255);
                                       int recoveredValue327;
                                       joinrecoveredValue324: {
                                 if (recoveredValue323 != 14) {
                                          recoveredValue327 = (int)(0);
                                          break joinrecoveredValue324;
                                       } else {
                                          recoveredValue327 = (int)(1);
                                          break joinrecoveredValue324;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprhjda)(this)).spr_u2026_ = ((recoveredValue327 & 1) != 0);
                                       int recoveredValue328 = (int)(recoveredValue59);
                                       int recoveredValue329 = (int)(recoveredValue55);
                                       int recoveredValue330 = (int)(recoveredValue201);
                                       int recoveredValue331 = (int)(recoveredValue322);
                                       int recoveredValue332 = (int)(recoveredValue55);
                                       recoveredValue49 = recoveredValue328;
                                       recoveredValue50 = recoveredValue329;
                                       recoveredValue51 = recoveredValue330;
                                       recoveredValue52 = recoveredValue331;
                                       recoveredValue53 = recoveredValue332;
                                       continue looprecoveredValue54;
                                    }
                                 }
                              }
                           }
                        } else {
                           boolean recoveredValue333 = recoveredValue39[0];
                           if ((recoveredValue333 ? 1 : 0) == 0) {
                              byte[] recoveredValue334 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_;
                              int recoveredValue335 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_;
                              int recoveredValue336 = (recoveredValue335 + 1);
                              ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_ = recoveredValue336;
                              recoveredValue334[recoveredValue335] = recoveredValue58;
                              int[] recoveredValue337 = com.spire.presentation.packages.sprjzca.spr_u2031_;
                              com.spire.presentation.packages.sprxbda recoveredValue338 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2031_;
                              int recoveredValue339 = ((com.spire.presentation.packages.sprxbda)(recoveredValue338)).ordinal();
                              int recoveredValue340 = recoveredValue337[recoveredValue339];
                              switch ((int)(recoveredValue340)) {
                                 case 1: {
                                 com.spire.presentation.packages.sprhjda recoveredValue341 = (com.spire.presentation.packages.sprhjda)(this);
                                 looprecoveredValue342: while (true) {
                                    if (0 != 0) {
                                       com.spire.presentation.packages.sprhjda recoveredValue343 = (com.spire.presentation.packages.sprhjda)(recoveredValue341);
                                       recoveredValue341 = recoveredValue343;
                                       continue looprecoveredValue342;
                                    } else {
                                       boolean recoveredValue344 = ((com.spire.presentation.packages.sprhjda)(recoveredValue341)).spr_u2026_;
                                       if ((recoveredValue344 ? 1 : 0) == 0) {
                                          char[] recoveredValue345 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                                          int recoveredValue346 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_;
                                          int recoveredValue347 = (recoveredValue346 - 1);
                                          char recoveredValue348 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u251B__u215C_((byte)(recoveredValue58));
                                          recoveredValue345[recoveredValue347] = recoveredValue348;
                                          int recoveredValue349 = (int)(recoveredValue59);
                                          int recoveredValue350 = (int)(recoveredValue55);
                                          int recoveredValue351 = (int)(recoveredValue51);
                                          int recoveredValue352 = (int)(recoveredValue52);
                                          recoveredValue44 = recoveredValue349;
                                          recoveredValue45 = recoveredValue350;
                                          recoveredValue46 = recoveredValue351;
                                          recoveredValue47 = recoveredValue352;
                                          continue looprecoveredValue48;
                                       } else {
                                          char[] recoveredValue353 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                                          int recoveredValue354 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_;
                                          int recoveredValue355 = (recoveredValue354 - 1);
                                          char recoveredValue356 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u250B__u215C_((byte)(recoveredValue58));
                                          recoveredValue353[recoveredValue355] = recoveredValue356;
                                          int recoveredValue357 = (int)(recoveredValue59);
                                          int recoveredValue358 = (int)(recoveredValue55);
                                          int recoveredValue359 = (int)(recoveredValue51);
                                          int recoveredValue360 = (int)(recoveredValue52);
                                          recoveredValue44 = recoveredValue357;
                                          recoveredValue45 = recoveredValue358;
                                          recoveredValue46 = recoveredValue359;
                                          recoveredValue47 = recoveredValue360;
                                          continue looprecoveredValue48;
                                       }
                                    }
                                 }
                                 }
                                 case 2: {
                                 boolean recoveredValue361 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2026_;
                                 if ((recoveredValue361 ? 1 : 0) == 0) {
                                    int recoveredValue362 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_;
                                    switch ((int)(recoveredValue362)) {
                                       case 1: {
                                       com.spire.presentation.packages.sprhjda recoveredValue363 = (com.spire.presentation.packages.sprhjda)(this);
                                       looprecoveredValue364: while (true) {
                                          if (0 != 0) {
                                             com.spire.presentation.packages.sprhjda recoveredValue365 = (com.spire.presentation.packages.sprhjda)(recoveredValue363);
                                             recoveredValue363 = recoveredValue365;
                                             continue looprecoveredValue364;
                                          } else {
                                             char[] recoveredValue366 = ((com.spire.presentation.packages.sprhjda)(recoveredValue363)).spr_u203C_;
                                             byte[] recoveredValue367 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_;
                                             byte recoveredValue368 = recoveredValue367[0];
                                             char recoveredValue369 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2507__u215B_((byte)((byte)(0)), (byte)(recoveredValue368));
                                             recoveredValue366[0] = recoveredValue369;
                                             int recoveredValue370 = (int)(recoveredValue59);
                                             int recoveredValue371 = (int)(recoveredValue55);
                                             int recoveredValue372 = (int)(recoveredValue51);
                                             int recoveredValue373 = (int)(recoveredValue52);
                                             recoveredValue44 = recoveredValue370;
                                             recoveredValue45 = recoveredValue371;
                                             recoveredValue46 = recoveredValue372;
                                             recoveredValue47 = recoveredValue373;
                                             continue looprecoveredValue48;
                                          }
                                       }
                                       }
                                       case 2: {
                                       char[] recoveredValue374 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                                       byte[] recoveredValue375 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_;
                                       byte recoveredValue376 = recoveredValue375[0];
                                       byte[] recoveredValue377 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_;
                                       byte recoveredValue378 = recoveredValue377[1];
                                       char recoveredValue379 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2507__u215B_((byte)(recoveredValue376), (byte)(recoveredValue378));
                                       recoveredValue374[0] = recoveredValue379;
                                       int recoveredValue380 = (int)(recoveredValue59);
                                       int recoveredValue381 = (int)(recoveredValue55);
                                       int recoveredValue382 = (int)(recoveredValue51);
                                       int recoveredValue383 = (int)(recoveredValue52);
                                       recoveredValue44 = recoveredValue380;
                                       recoveredValue45 = recoveredValue381;
                                       recoveredValue46 = recoveredValue382;
                                       recoveredValue47 = recoveredValue383;
                                       continue looprecoveredValue48;
                                       }
                                       case 3: {
                                       char[] recoveredValue384 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                                       byte[] recoveredValue385 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_;
                                       byte recoveredValue386 = recoveredValue385[2];
                                       char recoveredValue387 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2507__u215B_((byte)((byte)(0)), (byte)(recoveredValue386));
                                       recoveredValue384[1] = recoveredValue387;
                                       int recoveredValue388 = (int)(recoveredValue59);
                                       int recoveredValue389 = (int)(recoveredValue55);
                                       int recoveredValue390 = (int)(recoveredValue51);
                                       int recoveredValue391 = (int)(recoveredValue52);
                                       recoveredValue44 = recoveredValue388;
                                       recoveredValue45 = recoveredValue389;
                                       recoveredValue46 = recoveredValue390;
                                       recoveredValue47 = recoveredValue391;
                                       continue looprecoveredValue48;
                                       }
                                       default: {
                                       int recoveredValue392 = (int)(recoveredValue59);
                                       int recoveredValue393 = (int)(recoveredValue55);
                                       int recoveredValue394 = (int)(recoveredValue51);
                                       int recoveredValue395 = (int)(recoveredValue52);
                                       recoveredValue44 = recoveredValue392;
                                       recoveredValue45 = recoveredValue393;
                                       recoveredValue46 = recoveredValue394;
                                       recoveredValue47 = recoveredValue395;
                                       continue looprecoveredValue48;
                                       }
                                    }
                                 } else {
                                    char[] recoveredValue396 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                                    int recoveredValue397 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_;
                                    int recoveredValue398 = (recoveredValue397 - 1);
                                    char recoveredValue399 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u250B__u215C_((byte)(recoveredValue58));
                                    recoveredValue396[recoveredValue398] = recoveredValue399;
                                    int recoveredValue400 = (int)(recoveredValue59);
                                    int recoveredValue401 = (int)(recoveredValue55);
                                    int recoveredValue402 = (int)(recoveredValue51);
                                    int recoveredValue403 = (int)(recoveredValue52);
                                    recoveredValue44 = recoveredValue400;
                                    recoveredValue45 = recoveredValue401;
                                    recoveredValue46 = recoveredValue402;
                                    recoveredValue47 = recoveredValue403;
                                    continue looprecoveredValue48;
                                 }
                                 }
                                 case 3: {
                                 char[] recoveredValue404 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                                 int recoveredValue405 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_;
                                 int recoveredValue406 = (recoveredValue405 - 1);
                                 char recoveredValue407 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u250B__u215C_((byte)(recoveredValue58));
                                 recoveredValue404[recoveredValue406] = recoveredValue407;
                                 int recoveredValue408 = (int)(recoveredValue59);
                                 int recoveredValue409 = (int)(recoveredValue55);
                                 int recoveredValue410 = (int)(recoveredValue51);
                                 int recoveredValue411 = (int)(recoveredValue52);
                                 recoveredValue44 = recoveredValue408;
                                 recoveredValue45 = recoveredValue409;
                                 recoveredValue46 = recoveredValue410;
                                 recoveredValue47 = recoveredValue411;
                                 continue looprecoveredValue48;
                                 }
                                 default: {
                                 int recoveredValue412 = (int)(recoveredValue59);
                                 int recoveredValue413 = (int)(recoveredValue55);
                                 int recoveredValue414 = (int)(recoveredValue51);
                                 int recoveredValue415 = (int)(recoveredValue52);
                                 recoveredValue44 = recoveredValue412;
                                 recoveredValue45 = recoveredValue413;
                                 recoveredValue46 = recoveredValue414;
                                 recoveredValue47 = recoveredValue415;
                                 continue looprecoveredValue48;
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprxbda recoveredValue416 = recoveredValue42[0];
                              com.spire.presentation.packages.sprxbda recoveredValue417 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2031_;
                              joinrecoveredValue418: {
                        if (((java.lang.Object)(recoveredValue416)) == ((java.lang.Object)(recoveredValue417))) {
                                 
                                 break joinrecoveredValue418;
                              } else {
                                 com.spire.presentation.packages.sprxbda recoveredValue420 = recoveredValue42[0];
                                 ((com.spire.presentation.packages.sprhjda)(this)).spr_u2031_ = recoveredValue420;
                                 
                                 break joinrecoveredValue418;
                              }
                              }
                              ((com.spire.presentation.packages.sprhjda)(this)).spr_u2026_ = ((0 & 1) != 0);
                              int recoveredValue422 = 0;
                              byte[] recoveredValue423 = new byte[3];
                              ((com.spire.presentation.packages.sprhjda)(this)).spr_u2018_ = recoveredValue423;
                              char[] recoveredValue424 = new char[3];
                              ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_ = recoveredValue424;
                              ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_ = 0;
                              int recoveredValue425 = (int)(recoveredValue59);
                              int recoveredValue426 = (int)(recoveredValue55);
                              int recoveredValue427 = (int)(recoveredValue51);
                              int recoveredValue428 = (int)(recoveredValue422);
                              recoveredValue44 = recoveredValue425;
                              recoveredValue45 = recoveredValue426;
                              recoveredValue46 = recoveredValue427;
                              recoveredValue47 = recoveredValue428;
                              continue looprecoveredValue48;
                           }
                        }
                     }
                  }
               }
               }
               if ((arg5 ? 1 : 0) == 0) {
                  int recoveredValue433 = (recoveredValue431 - recoveredValue37);
                  return (int)(recoveredValue433);
               } else {
                  int recoveredValue434 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_;
                  if (recoveredValue434 <= 0) {
                     ((com.spire.presentation.packages.sprhjda)(this)).spr_u2504_();
                     int recoveredValue435 = (recoveredValue431 - recoveredValue37);
                     return (int)(recoveredValue435);
                  } else {
                     boolean recoveredValue436 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2026_;
                     if ((recoveredValue436 ? 1 : 0) != 0) {
                        int recoveredValue437 = 0;
                        int recoveredValue438 = (int)(recoveredValue431);
                        int recoveredValue439 = (int)(recoveredValue437);
                        int recoveredValue440 = (int)(0);
                        looprecoveredValue441: while (true) {
                           int recoveredValue442 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_;
                           if (recoveredValue440 >= recoveredValue442) {
                              ((com.spire.presentation.packages.sprhjda)(this)).spr_u2504_();
                              int recoveredValue443 = (recoveredValue438 - recoveredValue37);
                              return (int)(recoveredValue443);
                           } else {
                              char[] recoveredValue444 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                              int recoveredValue445 = recoveredValue438 + (1);
                              char recoveredValue446 = recoveredValue444[recoveredValue439];
                              int recoveredValue447 = recoveredValue439 + (1);
                              arg3[recoveredValue438] = recoveredValue446;
                              int recoveredValue448 = (int)(recoveredValue445);
                              int recoveredValue449 = (int)(recoveredValue447);
                              int recoveredValue450 = (int)(recoveredValue447);
                              recoveredValue438 = recoveredValue448;
                              recoveredValue439 = recoveredValue449;
                              recoveredValue440 = recoveredValue450;
                              continue looprecoveredValue441;
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprxbda recoveredValue451 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2031_;
                        com.spire.presentation.packages.sprxbda recoveredValue452 = com.spire.presentation.packages.sprxbda.spr_u2026_;
                        if (((java.lang.Object)(recoveredValue451)) == ((java.lang.Object)(recoveredValue452))) {
                           int recoveredValue453 = 0;
                           int recoveredValue454 = (int)(recoveredValue431);
                           int recoveredValue455 = (int)(recoveredValue453);
                           int recoveredValue456 = (int)(0);
                           looprecoveredValue457: while (true) {
                              int recoveredValue458 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_;
                              if (recoveredValue456 >= recoveredValue458) {
                                 ((com.spire.presentation.packages.sprhjda)(this)).spr_u2504_();
                                 int recoveredValue459 = (recoveredValue454 - recoveredValue37);
                                 return (int)(recoveredValue459);
                              } else {
                                 char[] recoveredValue460 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                                 int recoveredValue461 = recoveredValue454 + (1);
                                 char recoveredValue462 = recoveredValue460[recoveredValue455];
                                 int recoveredValue463 = recoveredValue455 + (1);
                                 arg3[recoveredValue454] = recoveredValue462;
                                 int recoveredValue464 = (int)(recoveredValue461);
                                 int recoveredValue465 = (int)(recoveredValue463);
                                 int recoveredValue466 = (int)(recoveredValue463);
                                 recoveredValue454 = recoveredValue464;
                                 recoveredValue455 = recoveredValue465;
                                 recoveredValue456 = recoveredValue466;
                                 continue looprecoveredValue457;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprxbda recoveredValue467 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u2031_;
                           com.spire.presentation.packages.sprxbda recoveredValue468 = com.spire.presentation.packages.sprxbda.spr_u203C_;
                           if (((java.lang.Object)(recoveredValue467)) != ((java.lang.Object)(recoveredValue468))) {
                              char[] recoveredValue469 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                              int recoveredValue470 = recoveredValue431 + (1);
                              char recoveredValue471 = recoveredValue469[0];
                              arg3[recoveredValue431] = recoveredValue471;
                              int recoveredValue472 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_;
                              int recoveredValue479;
                              joinrecoveredValue473: {
                        if (recoveredValue472 <= 2) {
                                 recoveredValue479 = (int)(recoveredValue470);
                                 break joinrecoveredValue473;
                              } else {
                                 char[] recoveredValue475 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                                 int recoveredValue476 = recoveredValue470 + (1);
                                 char recoveredValue477 = recoveredValue475[1];
                                 arg3[recoveredValue470] = recoveredValue477;
                                 recoveredValue479 = (int)(recoveredValue476);
                                 break joinrecoveredValue473;
                              }
                              }
                              ((com.spire.presentation.packages.sprhjda)(this)).spr_u2504_();
                              int recoveredValue480 = (recoveredValue479 - recoveredValue37);
                              return (int)(recoveredValue480);
                           } else {
                              int recoveredValue481 = 0;
                              int recoveredValue482 = (int)(recoveredValue431);
                              int recoveredValue483 = (int)(recoveredValue481);
                              int recoveredValue484 = (int)(0);
                              looprecoveredValue485: while (true) {
                                 int recoveredValue486 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u201D_;
                                 if (recoveredValue484 >= recoveredValue486) {
                                    ((com.spire.presentation.packages.sprhjda)(this)).spr_u2504_();
                                    int recoveredValue487 = (recoveredValue482 - recoveredValue37);
                                    return (int)(recoveredValue487);
                                 } else {
                                    char[] recoveredValue488 = ((com.spire.presentation.packages.sprhjda)(this)).spr_u203C_;
                                    int recoveredValue489 = recoveredValue482 + (1);
                                    char recoveredValue490 = recoveredValue488[recoveredValue483];
                                    int recoveredValue491 = recoveredValue483 + (1);
                                    arg3[recoveredValue482] = recoveredValue490;
                                    int recoveredValue492 = (int)(recoveredValue489);
                                    int recoveredValue493 = (int)(recoveredValue491);
                                    int recoveredValue494 = (int)(recoveredValue491);
                                    recoveredValue482 = recoveredValue492;
                                    recoveredValue483 = recoveredValue493;
                                    recoveredValue484 = recoveredValue494;
                                    continue looprecoveredValue485;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public int spr_u2157__u215B_/* $VF was: spr⅗⅛ */(byte[] abyte, int i, int j, char[] achar, int k) {
      return this.spr_u2533__u215C_/* $VF was: spr┳⅜ */(abyte, i, j, achar, k, false);
   }

   public char spr_u251B__u215C_/* $VF was: spr┛⅜ */(byte i) {
      switch (i & 0xFF) {
         case 0:

            boolean flag1 = false;
            return '\u0000';
         case 1:
            boolean flag = true;
            return '\u0001';
         case 2:
            byte b123 = 2;
            return '\u0002';
         case 3:
            byte b122 = 3;
            return '\u0003';
         case 4:
            byte b121 = 4;
            return '\u0004';
         case 5:
            byte b120 = 5;
            return '\u0005';
         case 6:
            byte b119 = 6;
            return '\u0006';
         case 7:
            byte b118 = 7;
            return '\u0007';
         case 8:
            byte b117 = 8;
            return '\b';
         case 9:
            byte b116 = 9;
            return '\t';
         case 10:
            byte b115 = 10;
            return '\n';
         case 11:
            byte b114 = 11;
            return '\u000b';
         case 12:
            byte b113 = 12;
            return '\f';
         case 13:
            byte b112 = 13;
            return '\r';
         case 14:
         case 15:
         case 63:
         default:
            byte b111 = 63;
            return '?';
         case 16:
            byte b110 = 16;
            return '\u0010';
         case 17:
            byte b109 = 17;
            return '\u0011';
         case 18:
            byte b108 = 18;
            return '\u0012';
         case 19:
            byte b107 = 19;
            return '\u0013';
         case 20:
            byte b106 = 20;
            return '\u0014';
         case 21:
            byte b105 = 21;
            return '\u0015';
         case 22:
            byte b104 = 22;
            return '\u0016';
         case 23:
            byte b103 = 23;
            return '\u0017';
         case 24:
            byte b102 = 24;
            return '\u0018';
         case 25:
            byte b101 = 25;
            return '\u0019';
         case 26:
            byte b100 = 26;
            return '\u001a';
         case 27:
            byte b99 = 27;
            return '\u001b';
         case 28:
            byte b98 = 28;
            return '\u001c';
         case 29:
            byte b97 = 29;
            return '\u001d';
         case 30:
            byte b96 = 30;
            return '\u001e';
         case 31:
            byte b95 = 31;
            return '\u001f';
         case 32:
            byte b94 = 32;
            return ' ';
         case 33:
            byte b93 = 33;
            return '!';
         case 34:
            byte b92 = 34;
            return '"';
         case 35:
            byte b91 = 35;
            return '#';
         case 36:
            byte b90 = 36;
            return '$';
         case 37:
            byte b89 = 37;
            return '%';
         case 38:
            byte b88 = 38;
            return '&';
         case 39:
            byte b87 = 39;
            return '\'';
         case 40:
            byte b86 = 40;
            return '(';
         case 41:
            byte b85 = 41;
            return ')';
         case 42:
            byte b84 = 42;
            return '*';
         case 43:
            byte b83 = 43;
            return '+';
         case 44:
            byte b82 = 44;
            return ',';
         case 45:
            byte b81 = 45;
            return '-';
         case 46:
            byte b80 = 46;
            return '.';
         case 47:
            byte b79 = 47;
            return '/';
         case 48:
            byte b78 = 48;
            return '0';
         case 49:
            byte b77 = 49;
            return '1';
         case 50:
            byte b76 = 50;
            return '2';
         case 51:
            byte b75 = 51;
            return '3';
         case 52:
            byte b74 = 52;
            return '4';
         case 53:
            byte b73 = 53;
            return '5';
         case 54:
            byte b72 = 54;
            return '6';
         case 55:
            byte b71 = 55;
            return '7';
         case 56:
            byte b70 = 56;
            return '8';
         case 57:
            byte b69 = 57;
            return '9';
         case 58:
            byte b68 = 58;
            return ':';
         case 59:
            byte b67 = 59;
            return ';';
         case 60:
            byte b66 = 60;
            return '<';
         case 61:
            byte b65 = 61;
            return '=';
         case 62:
            byte b64 = 62;
            return '>';
         case 64:
            byte b63 = 64;
            return '@';
         case 65:
            byte b62 = 65;
            return 'A';
         case 66:
            byte b61 = 66;
            return 'B';
         case 67:
            byte b60 = 67;
            return 'C';
         case 68:
            byte b59 = 68;
            return 'D';
         case 69:
            byte b58 = 69;
            return 'E';
         case 70:
            byte b57 = 70;
            return 'F';
         case 71:
            byte b56 = 71;
            return 'G';
         case 72:
            byte b55 = 72;
            return 'H';
         case 73:
            byte b54 = 73;
            return 'I';
         case 74:
            byte b53 = 74;
            return 'J';
         case 75:
            byte b52 = 75;
            return 'K';
         case 76:
            byte b51 = 76;
            return 'L';
         case 77:
            byte b50 = 77;
            return 'M';
         case 78:
            byte b49 = 78;
            return 'N';
         case 79:
            byte b48 = 79;
            return 'O';
         case 80:
            byte b47 = 80;
            return 'P';
         case 81:
            byte b46 = 81;
            return 'Q';
         case 82:
            byte b45 = 82;
            return 'R';
         case 83:
            byte b44 = 83;
            return 'S';
         case 84:
            byte b43 = 84;
            return 'T';
         case 85:
            byte b42 = 85;
            return 'U';
         case 86:
            byte b41 = 86;
            return 'V';
         case 87:
            byte b40 = 87;
            return 'W';
         case 88:
            byte b39 = 88;
            return 'X';
         case 89:
            byte b38 = 89;
            return 'Y';
         case 90:
            byte b37 = 90;
            return 'Z';
         case 91:
            byte b36 = 91;
            return '[';
         case 92:
            byte b35 = 92;
            return '\\';
         case 93:
            byte b34 = 93;
            return ']';
         case 94:
            byte b33 = 94;
            return '^';
         case 95:
            byte b32 = 95;
            return '_';
         case 96:
            byte b31 = 96;
            return '`';
         case 97:
            byte b30 = 97;
            return 'a';
         case 98:
            byte b29 = 98;
            return 'b';
         case 99:
            byte b28 = 99;
            return 'c';
         case 100:
            byte b27 = 100;
            return 'd';
         case 101:
            byte b26 = 101;
            return 'e';
         case 102:
            byte b25 = 102;
            return 'f';
         case 103:
            byte b24 = 103;
            return 'g';
         case 104:
            byte b23 = 104;
            return 'h';
         case 105:
            byte b22 = 105;
            return 'i';
         case 106:
            byte b21 = 106;
            return 'j';
         case 107:
            byte b20 = 107;
            return 'k';
         case 108:
            byte b19 = 108;
            return 'l';
         case 109:
            byte b18 = 109;
            return 'm';
         case 110:
            byte b17 = 110;
            return 'n';
         case 111:
            byte b16 = 111;
            return 'o';
         case 112:
            byte b15 = 112;
            return 'p';
         case 113:
            byte b14 = 113;
            return 'q';
         case 114:
            byte b13 = 114;
            return 'r';
         case 115:
            byte b12 = 115;
            return 's';
         case 116:
            byte b11 = 116;
            return 't';
         case 117:
            byte b10 = 117;
            return 'u';
         case 118:
            byte b9 = 118;
            return 'v';
         case 119:
            byte b8 = 119;
            return 'w';
         case 120:
            byte b7 = 120;
            return 'x';
         case 121:
            byte b6 = 121;
            return 'y';
         case 122:
            byte b5 = 122;
            return 'z';
         case 123:
            byte b4 = 123;
            return '{';
         case 124:
            byte b3 = 124;
            return '|';
         case 125:
            byte b2 = 125;
            return '}';
         case 126:
            byte b1 = 126;
            return '~';
         case 127:
            byte b0 = 127;
            return '\u007f';
         case 128:
            short short61 = 128;
            return '\u0080';
         case 129:
            short short60 = 12539;
            return '・';
         case 130:
            short short59 = 12539;
            return '・';
         case 131:
            short short58 = 12539;
            return '・';
         case 132:
            short short57 = 12539;
            return '・';
         case 133:
            short short56 = 12539;
            return '・';
         case 134:
            short short55 = 12539;
            return '・';
         case 135:
            short short54 = 12539;
            return '・';
         case 136:
            short short53 = 12539;
            return '・';
         case 137:
            short short52 = 12539;
            return '・';
         case 138:
            short short51 = 12539;
            return '・';
         case 139:
            short short50 = 12539;
            return '・';
         case 140:
            short short49 = 12539;
            return '・';
         case 141:
            short short48 = 12539;
            return '・';
         case 142:
            short short47 = 12539;
            return '・';
         case 143:
            short short46 = 12539;
            return '・';
         case 144:
            short short45 = 12539;
            return '・';
         case 145:
            short short44 = 12539;
            return '・';
         case 146:
            short short43 = 12539;
            return '・';
         case 147:
            short short42 = 12539;
            return '・';
         case 148:
            short short41 = 12539;
            return '・';
         case 149:
            short short40 = 12539;
            return '・';
         case 150:
            short short39 = 12539;
            return '・';
         case 151:
            short short38 = 12539;
            return '・';
         case 152:
            short short37 = 12539;
            return '・';
         case 153:
            short short36 = 12539;
            return '・';
         case 154:
            short short35 = 12539;
            return '・';
         case 155:
            short short34 = 12539;
            return '・';
         case 156:
            short short33 = 12539;
            return '・';
         case 157:
            short short32 = 12539;
            return '・';
         case 158:
            short short31 = 12539;
            return '・';
         case 159:
            short short30 = 12539;
            return '・';
         case 160:
            char c66 = '\uf8f0';
            return '\uf8f0';
         case 161:
            char c65 = '｡';
            return '｡';
         case 162:
            char c64 = '｢';
            return '｢';
         case 163:
            char c63 = '｣';
            return '｣';
         case 164:
            char c62 = '､';
            return '､';
         case 165:
            char c61 = '･';
            return '･';
         case 166:
            char c60 = 'ｦ';
            return 'ｦ';
         case 167:
            char c59 = 'ｧ';
            return 'ｧ';
         case 168:
            char c58 = 'ｨ';
            return 'ｨ';
         case 169:
            char c57 = 'ｩ';
            return 'ｩ';
         case 170:
            char c56 = 'ｪ';
            return 'ｪ';
         case 171:
            char c55 = 'ｫ';
            return 'ｫ';
         case 172:
            char c54 = 'ｬ';
            return 'ｬ';
         case 173:
            char c53 = 'ｭ';
            return 'ｭ';
         case 174:
            char c52 = 'ｮ';
            return 'ｮ';
         case 175:
            char c51 = 'ｯ';
            return 'ｯ';
         case 176:
            char c50 = 'ｰ';
            return 'ｰ';
         case 177:
            char c49 = 'ｱ';
            return 'ｱ';
         case 178:
            char c48 = 'ｲ';
            return 'ｲ';
         case 179:
            char c47 = 'ｳ';
            return 'ｳ';
         case 180:
            char c46 = 'ｴ';
            return 'ｴ';
         case 181:
            char c45 = 'ｵ';
            return 'ｵ';
         case 182:
            char c44 = 'ｶ';
            return 'ｶ';
         case 183:
            char c43 = 'ｷ';
            return 'ｷ';
         case 184:
            char c42 = 'ｸ';
            return 'ｸ';
         case 185:
            char c41 = 'ｹ';
            return 'ｹ';
         case 186:
            char c40 = 'ｺ';
            return 'ｺ';
         case 187:
            char c39 = 'ｻ';
            return 'ｻ';
         case 188:
            char c38 = 'ｼ';
            return 'ｼ';
         case 189:
            char c37 = 'ｽ';
            return 'ｽ';
         case 190:
            char c36 = 'ｾ';
            return 'ｾ';
         case 191:
            char c35 = 'ｿ';
            return 'ｿ';
         case 192:
            char c34 = 'ﾀ';
            return 'ﾀ';
         case 193:
            char c33 = 'ﾁ';
            return 'ﾁ';
         case 194:
            char c32 = 'ﾂ';
            return 'ﾂ';
         case 195:
            char c31 = 'ﾃ';
            return 'ﾃ';
         case 196:
            char c30 = 'ﾄ';
            return 'ﾄ';
         case 197:
            char c29 = 'ﾅ';
            return 'ﾅ';
         case 198:
            char c28 = 'ﾆ';
            return 'ﾆ';
         case 199:
            char c27 = 'ﾇ';
            return 'ﾇ';
         case 200:
            char c26 = 'ﾈ';
            return 'ﾈ';
         case 201:
            char c25 = 'ﾉ';
            return 'ﾉ';
         case 202:
            char c24 = 'ﾊ';
            return 'ﾊ';
         case 203:
            char c23 = 'ﾋ';
            return 'ﾋ';
         case 204:
            char c22 = 'ﾌ';
            return 'ﾌ';
         case 205:
            char c21 = 'ﾍ';
            return 'ﾍ';
         case 206:
            char c20 = 'ﾎ';
            return 'ﾎ';
         case 207:
            char c19 = 'ﾏ';
            return 'ﾏ';
         case 208:
            char c18 = 'ﾐ';
            return 'ﾐ';
         case 209:
            char c17 = 'ﾑ';
            return 'ﾑ';
         case 210:
            char c16 = 'ﾒ';
            return 'ﾒ';
         case 211:
            char c15 = 'ﾓ';
            return 'ﾓ';
         case 212:
            char c14 = 'ﾔ';
            return 'ﾔ';
         case 213:
            char c13 = 'ﾕ';
            return 'ﾕ';
         case 214:
            char c12 = 'ﾖ';
            return 'ﾖ';
         case 215:
            char c11 = 'ﾗ';
            return 'ﾗ';
         case 216:
            char c10 = 'ﾘ';
            return 'ﾘ';
         case 217:
            char c9 = 'ﾙ';
            return 'ﾙ';
         case 218:
            char c8 = 'ﾚ';
            return 'ﾚ';
         case 219:
            char c7 = 'ﾛ';
            return 'ﾛ';
         case 220:
            char c6 = 'ﾜ';
            return 'ﾜ';
         case 221:
            char c5 = 'ﾝ';
            return 'ﾝ';
         case 222:
            char c4 = 'ﾞ';
            return 'ﾞ';
         case 223:
            char c3 = 'ﾟ';
            return 'ﾟ';
         case 224:
            short short29 = 12539;
            return '・';
         case 225:
            short short28 = 12539;
            return '・';
         case 226:
            short short27 = 12539;
            return '・';
         case 227:
            short short26 = 12539;
            return '・';
         case 228:
            short short25 = 12539;
            return '・';
         case 229:
            short short24 = 12539;
            return '・';
         case 230:
            short short23 = 12539;
            return '・';
         case 231:
            short short22 = 12539;
            return '・';
         case 232:
            short short21 = 12539;
            return '・';
         case 233:
            short short20 = 12539;
            return '・';
         case 234:
            short short19 = 12539;
            return '・';
         case 235:
            short short18 = 12539;
            return '・';
         case 236:
            short short17 = 12539;
            return '・';
         case 237:
            short short16 = 12539;
            return '・';
         case 238:
            short short15 = 12539;
            return '・';
         case 239:
            short short14 = 12539;
            return '・';
         case 240:
            short short13 = 12539;
            return '・';
         case 241:
            short short12 = 12539;
            return '・';
         case 242:
            short short11 = 12539;
            return '・';
         case 243:
            short short10 = 12539;
            return '・';
         case 244:
            short short9 = 12539;
            return '・';
         case 245:
            short short8 = 12539;
            return '・';
         case 246:
            short short7 = 12539;
            return '・';
         case 247:
            short short6 = 12539;
            return '・';
         case 248:
            short short5 = 12539;
            return '・';
         case 249:
            short short4 = 12539;
            return '・';
         case 250:
            short short3 = 12539;
            return '・';
         case 251:
            short short2 = 12539;
            return '・';
         case 252:
            short short1 = 12539;
            return '・';
         case 253:
            char c2 = '\uf8f1';
            return '\uf8f1';
         case 254:
            char c1 = '\uf8f2';
            return '\uf8f2';
         case 255:
            char c0 = '\uf8f3';
            return '\uf8f3';
      }
   }
}
