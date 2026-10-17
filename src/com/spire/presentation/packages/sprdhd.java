package com.spire.presentation.packages;

public class sprdhd implements sprff {
   private boolean spr_u00A9_ = false;
   private int spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   private boolean spr_u2018_;
   private int spr_u2020_;
   private static final int spr_u2026_ = -1640531527;
   private static final int spr_u203C_ = 32;
   private static final int spr_u201D_ = -957401312;
   private static final int spr_u2031_ = 8;

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 8;
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) {
      if (!this.spr_u00A9_) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, this.spr_u2589_/* $VF was: spr▉ */()).append(sprkep.spr_u2156__u201C_/* $VF was: spr⅖“ */("sc<ysd=d'd2a:~6i")).toString()
         );
      } else if (i + 8 > abyte.length) {
         throw new sprjkd(sprdfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u007f\u001ed\u001a1\fd\bw\u000bcNe\u0001~Nb\u0006~\u001ce"));
      } else if (j + 8 > abyte1.length) {
         throw new spreid(sprkep.spr_u2156__u201C_/* $VF was: spr⅖“ */("b&y#x'-1x5k6\u007fsy<bs~;b!y"));
      } else {
         return this.spr_u2018_ ? this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(abyte, i, abyte1, j) : this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(abyte, i, abyte1, j);
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      if (!(sprt instanceof sprnld)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0, sprdfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u0000g\u000f}\u0007uNa\u000fc\u000f|\u000be\u000bcNa\u000fb\u001dt\n1\u001a~NE+PNx\u0000x\u001a1C1")
               )
               .append(sprt.getClass().getName())
               .toString()
         );
      }

      this.spr_u2018_ = (boolean)i;
      this.spr_u00A9_ = true;
      sprnld sprnld = (sprnld)sprt;
      this.spr_u2501__u2022_/* $VF was: spr━• */(sprnld.spr_u2447_/* $VF was: spr⑇ */());
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprkep.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y\u0016L");
   }

       private /* synthetic */ void spr_u2501__u2022_(byte[] arg0) {
           if (arg0.length != 16) {
               throw new IllegalArgumentException(sprdfq.spr_u2156__u201C_("%t\u00171\u001dx\u0014tN|\u001bb\u001a1\ftN \\)Ns\u0007e\u001d?"));
           }
           this.spr_u2020_ = this.spr_u257E__uFE3B_(arg0, 0);
           this.spr_u2019_ = this.spr_u257E__uFE3B_(arg0, 4);
           this.spr_u00B6_ = this.spr_u257E__uFE3B_(arg0, 8);
           this.spr_u201C_ = this.spr_u257E__uFE3B_(arg0, 12);
       }

       private /* synthetic */ int spr_u2103__uFE3C_(byte[] byArray, int n, byte[] byArray2, int n2) {
           int n3;
           sprdhd sprdhd2 = this;
           int n4 = sprdhd2.spr_u257E__uFE3B_((byte[])byArray, (int)n);
           int n5 = sprdhd2.spr_u257E__uFE3B_(byArray, (int)(n + 4));
           int n6 = -957401312;
           int n7 = n3 = 0;
           while (n7 != 32) {
               n4 -= ((n5 -= (n4 << 4) + this.spr_u00B6_ ^ n4 + n6 ^ (n4 >>> 5) + this.spr_u201C_) << 4) + this.spr_u2020_ ^ n5 + n6 ^ (n5 >>> 5) + this.spr_u2019_;
               n6 += 1640531527;
               n7 = ++n3;
           }
           this.spr_u258E__uFE3C_(n4, (byte[])byArray2, (int)n2);
           this.spr_u258E__uFE3C_(n5, (byte[])byArray2, (int)(n2 + 4));
           return 8;
       }

       private /* synthetic */ int spr_u2501__uFE3C_(byte[] byArray, int n, byte[] byArray2, int n2) {
           int n3;
           sprdhd sprdhd2 = this;
           int n4 = sprdhd2.spr_u257E__uFE3B_((byte[])byArray, (int)n);
           int n5 = sprdhd2.spr_u257E__uFE3B_(byArray, (int)(n + 4));
           int n6 = 0;
           int n7 = n3 = 0;
           while (n7 != 32) {
               n5 += ((n4 += (n5 << 4) + this.spr_u2020_ ^ n5 + (n6 -= 1640531527) ^ (n5 >>> 5) + this.spr_u2019_) << 4) + this.spr_u00B6_ ^ n4 + n6 ^ (n4 >>> 5) + this.spr_u201C_;
               n7 = ++n3;
           }
           this.spr_u258E__uFE3C_(n4, (byte[])byArray2, (int)n2);
           this.spr_u258E__uFE3C_(n5, (byte[])byArray2, (int)(n2 + 4));
           return 8;
       }

   
       private /* synthetic */ int spr_u257E__uFE3B_(byte[] arg0, int arg1) {
           return arg0[arg1] << 24 | (arg0[++arg1] & 0xFF) << 16 | (arg0[++arg1] & 0xFF) << 8 | arg0[++arg1] & 0xFF;
       }

   
       private /* synthetic */ void spr_u258E__uFE3C_(int arg0, byte[] arg1, int arg2) {
           byte[] byArray = arg1;
           byte[] byArray2 = arg1;
           byArray[arg2++] = (byte)(arg0 >>> 24);
           byArray2[arg2++] = (byte)(arg0 >>> 16);
           byArray[arg2++] = (byte)(arg0 >>> 8);
           byArray2[arg2] = (byte)arg0;
       }
}
