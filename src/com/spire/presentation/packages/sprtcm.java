package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

public class sprtcm extends InputStream implements sprnx {
   private final InputStream spr_u224C_;
   private final int spr_u232D_;

   @Override
   public int available() throws IOException {
      return this.spr_u224C_.available();
   }

   public sprtcm(InputStream inputstream, int i) {
      this.spr_u224C_ = inputstream;
      this.spr_u232D_ = i;
   }

   @Override
   public int read() throws IOException {
      return this.spr_u224C_.read();
   }

   public sprtcm(InputStream inputstream) {
      this(inputstream, sprtbm.spr_u2594__u21C6_/* $VF was: spr▔⇆ */(inputstream));
   }

   public sprpnl spr_u2446__u2476_/* $VF was: spr⑆⑶ */() throws IOException {
      int i = this.read();
      int j = 0;
      if (i < 0) {
         return null;
      }

      boolean flag = false;
      sprtcm sprtcm;
      if (i < 192) {
         j = i;
         sprtcm = this;
      } else if (i <= 223) {
         j = (i - 192 << 8) + this.spr_u224C_.read() + 192;
         sprtcm = this;
      } else {
         if (i != 255) {
            throw new IOException(sprshl.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u0018+\u000e>\u0013-\u0002+\u0012n\u001a+\u0018)\u0002&V&\u0013/\u0012+\u0004"));
         }

         flag = true;
         int k1 = this.spr_u224C_.read() << 24 | this.spr_u224C_.read() << 16 | this.spr_u224C_.read() << 8;
         sprtcm = this;
         j = k1 | this.spr_u224C_.read();
      }

      int k;
      if ((k = sprtcm.spr_u224C_.read()) < 0) {
         throw new EOFException(
            sprclg.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "<\u0018,\u000e9\u0013*\u0002,\u0012i3\u00060i\u0004,\u0017-\u001f'\u0011i\u0005 \u0011'\u0017=\u0003;\u0013i\u0005<\u0014i\u0006(\u0015\"\u0013="
            )
         );
      }

      if (j > 0 && (j <= this.spr_u232D_ || j <= 2048)) {
         byte[] abyte1 = new byte[j - 1];
         boolean flag2 = true;
         byte[] abyte = abyte1;
         int l = sprkqe.spr_u222F__u201D_/* $VF was: spr∯” */(this.spr_u224C_, abyte);
         boolean flag1 = (k & 128) != 0;
         int i1 = k & 127;
         int j1;
         if (l != abyte.length) {
            switch (i1) {
               case 2:

                  abyte = this.spr_u06E9__u2500_/* $VF was: spr۩─ */(
                     abyte, 4, l, sprclg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u001f.\u0018(\u0002<\u0004,V\n\u0004,\u0017=\u001f&\u0018i\" \u001b,")
                  );
                  j1 = i1;
                  break;
               case 3:
                  abyte = this.spr_u06E9__u2500_/* $VF was: spr۩─ */(
                     abyte, 4, l, sprclg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u001f.\u0018(\u0002<\u0004,V\f\u000e9\u001f;\u0017=\u001f&\u0018i\" \u001b,")
                  );
                  j1 = i1;
                  break;
               case 9:
                  abyte = this.spr_u06E9__u2500_/* $VF was: spr۩─ */(
                     abyte, 4, l, sprshl.spr_u2156__u201C_/* $VF was: spr⅖“ */("%'\u0011 \u0017:\u0003<\u0013n=+\u000fn36\u0006'\u0004/\u0002'\u0019 V\u001a\u001f#\u0013")
                  );
                  j1 = i1;
                  break;
               case 16:
                  abyte = this.spr_u06E9__u2500_/* $VF was: spr۩─ */(abyte, 8, l, "Issuer");
                  j1 = i1;
                  break;
               default:
                  throw new EOFException(
                     sprshl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002<\u0003 \u0015/\u0002+\u0012n\u0005;\u0014>\u0017-\u001d+\u0002n\u0012/\u0002/X")
                  );
            }
         } else {
            j1 = i1;
         }

         switch (j1) {
            case 2:
               return new sprmpl(flag1, flag, abyte);
            case 3:
               return new sprusl(flag1, flag, abyte);
            case 4:
               return new sprvyl(flag1, flag, abyte);
            case 5:
               return new spriql(flag1, flag, abyte);
            case 6:
               return new sprsam(flag1, flag, abyte);
            case 7:
               return new sprhjm(flag1, flag, abyte);
            case 8:
            case 10:
            case 13:
            case 14:
            case 15:
            case 17:
            case 18:
            case 19:
            case 23:
            case 24:
            case 34:
            case 36:
            case 37:
            case 38:
            default:
               return new sprpnl(i1, flag1, flag, abyte);
            case 9:
               return new sprphm(flag1, flag, abyte);
            case 11:
            case 21:
            case 22:
            case 39:
               return new sprscm(i1, flag1, flag, abyte);
            case 12:
               return new sprsyl(flag1, flag, abyte);
            case 16:
               return new sprxyl(flag1, flag, abyte);
            case 20:
               return new sprpzl(flag1, flag, abyte);
            case 25:
               return new sprkcm(flag1, flag, abyte);
            case 26:
               return new sprszl(flag1, flag, abyte);
            case 27:
               return new sprkgm(flag1, flag, abyte);
            case 28:
               return new sprbxl(flag1, flag, abyte);
            case 29:
               return new sprtxl(flag1, flag, abyte);
            case 30:
               return new sprcjm(flag1, flag, abyte);
            case 31:
               return new sprxtl(flag1, flag, abyte);
            case 32:
               return new sprjam(flag1, flag, abyte);
            case 33:
               return new sprozl(flag1, flag, abyte);
            case 35:
               return new sprjim(flag1, flag, abyte);
         }
      } else {
         throw new EOFException(
            sprshl.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0019;\u0002n\u0019(V<\u0017 \u0011+V*\u0017:\u0017n\u0010!\u0003 \u0012n\u001f V=\u001f)\u0018/\u0002;\u0004+V=\u0003,V>\u0017-\u001d+\u0002"
            )
         );
      }
   }

   private byte[] spr_u06E9__u2500_(byte[] arg0, int arg1, int arg2, String arg3) throws EOFException {
      if (arg2 != arg1) {
         throw new EOFException((new StringBuilder()).insert(0, sprshl.spr_u2156__u201C_(":\u0004;\u0018-\u0017:\u0013*V")).append(arg3).append(sprclg.spr_u2156__u201C_("V:\u0003+\u0006(\u0015\"\u0013=V-\u0017=\u0017g")).toString());
      } else {
         return sproze.spr_u25A7__u201D_(arg0, 0, arg1);
      }
   }
}
