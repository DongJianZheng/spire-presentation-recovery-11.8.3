package com.spire.psmodel.ai.common.okio;

import com.spire.presentation.packages.sprnjb;
import com.spire.presentation.packages.sprpup;

public class Deflater {
   public static final boolean spr_u201C_ = !Deflater.class.desiredAssertionStatus();

   private long spr_uFE3C_;
   private int spr_u2023_;
   public static final int spr_u2013_ = 0;
   public static final int spr_uFEFF__u2014_ = -1;
   private int spr_u00AC_;
   public static final int spr_uFE3B_ = 3;
   public static final int spr_u203B_ = 8;
   public static final int spr_u00A7_ = 1;
   private final sprpup spr_u2046_;
   private byte[] spr_u2122_;
   private long spr_u2021_;
   private int spr_u2022_;
   public static final int spr_u00AE_ = 0;
   public static final int spr_u00A9_ = 0;
   private int spr_u2019_;
   private boolean spr_u00B6_;
   private boolean spr_u2018_;
   private boolean spr_u2020_;
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 9;
   public static final int spr_u2031_ = 1;

   static {
      initIDs();
   }

   public void spr_u2546__u2510_/* $VF was: spr╆┐ */(int i) {
      if ((i < 0 || i > 9) && i != -1) {
         throw new IllegalArgumentException(sprnjb.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u000e+\u00011\t9@>\u000f0\u0010/\u0005.\u00134\u000f3@1\u0005+\u00051"));
      }

      synchronized (this.spr_u2046_) {
         if (this.spr_u00AC_ != i) {
            this.spr_u00AC_ = i;
            this.spr_u2018_ = true;
         }
      }
   }

   public int spr_u2547__u2536_/* $VF was: spr╇┶ */() {
      synchronized (this.spr_u2046_) {
         this.spr_u222B__u2536_/* $VF was: spr∫┶ */();
         return getAdler(this.spr_u2046_.spr_u244A__u2523_/* $VF was: spr⑊┣ */());
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean spr_u233B__u2536_/* $VF was: spr⌻┶ */() {
      sprpup sprpupx = this.spr_u2046_;
      synchronized (this.spr_u2046_) {
         boolean flag;
         sprpup sprpupx__local62_17 = sprpupx;
         if (this.spr_u2019_ <= 0) {
            flag = true;
         } else {
            flag = false;
         }

         // $VF: monitorexit
         return flag;
      }
   }

   public int spr_u2521__u2504_/* $VF was: spr┡┄ */() {
      return (int)this.spr_u250C__u2536_/* $VF was: spr┌┶ */();
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      synchronized (this.spr_u2046_) {
         this.spr_u222B__u2536_/* $VF was: spr∫┶ */();
         reset(this.spr_u2046_.spr_u244A__u2523_/* $VF was: spr⑊┣ */());
         this.spr_u00B6_ = false;
         this.spr_u2020_ = false;
         this.spr_u2023_ = this.spr_u2019_ = 0;
         this.spr_u2021_ = this.spr_uFE3C_ = 0L;
      }
   }

   public void spr_u2547__uFE34_/* $VF was: spr╇︴ */() {
      synchronized (this.spr_u2046_) {
         this.spr_u00B6_ = true;
      }
   }

   public int spr_u2019__u2504_/* $VF was: spr’┄ */() {
      return (int)this.spr_u2021__u2505_/* $VF was: spr‡┅ */();
   }

   public void spr_u2588__u2504_/* $VF was: spr█┄ */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new NullPointerException();
      }

      if (i >= 0 && j >= 0 && i <= abyte.length - j) {
         synchronized (this.spr_u2046_) {
            this.spr_u222B__u2536_/* $VF was: spr∫┶ */();
            setDictionary(this.spr_u2046_.spr_u244A__u2523_/* $VF was: spr⑊┣ */(), abyte, i, j);
         }
      } else {
         throw new ArrayIndexOutOfBoundsException();
      }
   }

   public void spr_u2502__u00AE_/* $VF was: spr│® */() {
      synchronized (this.spr_u2046_) {
         long i = this.spr_u2046_.spr_u244A__u2523_/* $VF was: spr⑊┣ */();
         this.spr_u2046_.spr_u222D_/* $VF was: spr∭ */();
         if (i != 0L) {
            end(i);
            this.spr_u2122_ = null;
         }
      }
   }

   public void spr_u2530__u2504_/* $VF was: spr┰┄ */(int i) {
      switch (i) {
         case 0:
         case 1:
         case 2:
            synchronized (this.spr_u2046_) {
               if (this.spr_u2022_ != i) {
                  this.spr_u2022_ = i;
                  this.spr_u2018_ = true;
               }

               return;
            }
         default:
            throw new IllegalArgumentException();
      }
   }

   public Deflater() {
      this(-1, false);
   }

   public void spr_u251B__u2536_/* $VF was: spr┛┶ */(byte[] abyte) {
      this.spr_u232C__u2536_/* $VF was: spr⌬┶ */(abyte, 0, abyte.length);
   }

   @Override
   public void finalize() {
      this.spr_u2502__u00AE_/* $VF was: spr│® */();
   }

   public int spr_u25A9__u252B_/* $VF was: spr▩┫ */(byte[] abyte) {
      return this.spr_u25A1__u252B_/* $VF was: spr□┫ */(abyte, 0, abyte.length, 0);
   }

   public boolean spr_u258C__u252B_/* $VF was: spr▌┫ */() {
      synchronized (this.spr_u2046_) {
         return this.spr_u2020_;
      }
   }

   public int spr_u253E__u2536_/* $VF was: spr┾┶ */(byte[] abyte, int i, int j) {
      return this.spr_u25A1__u252B_/* $VF was: spr□┫ */(abyte, i, j, 0);
   }

   public int spr_u25A1__u252B_/* $VF was: spr□┫ */(byte[] abyte, int i, int j, int k) {
      if (abyte == null) {
         throw new NullPointerException();
      }

      if (i >= 0 && j >= 0 && i <= abyte.length - j) {
         synchronized (this.spr_u2046_) {
            this.spr_u222B__u2536_/* $VF was: spr∫┶ */();
            if (k != 0 && k != 2 && k != 3) {
               throw new IllegalArgumentException();
            }

            int l = this.spr_u2019_;
            int i1 = this.deflateBytes(this.spr_u2046_.spr_u244A__u2523_/* $VF was: spr⑊┣ */(), abyte, i, j, k);
            this.spr_uFE3C_ += i1;
            this.spr_u2021_ = this.spr_u2021_ + (l - this.spr_u2019_);
            return i1;
         }
      } else {
         throw new ArrayIndexOutOfBoundsException();
      }
   }

   public Deflater(int i, boolean j) {
      byte[] abyte = new byte[0];
      boolean flag = true;
      this.spr_u2122_ = abyte;
      this.spr_u00AC_ = i;
      this.spr_u2022_ = 0;
      this.spr_u2046_ = new sprpup(init(i, 0, (boolean)j));
   }

   public void spr_u244A__u2503_/* $VF was: spr⑊┃ */(byte[] abyte) {
      this.spr_u2588__u2504_/* $VF was: spr█┄ */(abyte, 0, abyte.length);
   }

   public void spr_u232C__u2536_/* $VF was: spr⌬┶ */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new NullPointerException();
      }

      if (i >= 0 && j >= 0 && i <= abyte.length - j) {
         synchronized (this.spr_u2046_) {
            this.spr_u2122_ = abyte;
            this.spr_u2023_ = i;
            this.spr_u2019_ = j;
         }
      } else {
         throw new ArrayIndexOutOfBoundsException();
      }
   }

   public long spr_u2021__u2505_/* $VF was: spr‡┅ */() {
      synchronized (this.spr_u2046_) {
         this.spr_u222B__u2536_/* $VF was: spr∫┶ */();
         return this.spr_uFE3C_;
      }
   }

   public Deflater(int i) {
      this(i, false);
   }

   public long spr_u250C__u2536_/* $VF was: spr┌┶ */() {
      synchronized (this.spr_u2046_) {
         this.spr_u222B__u2536_/* $VF was: spr∫┶ */();
         return this.spr_u2021_;
      }
   }

   private void spr_u222B__u2536_() {
      boolean recoveredValue0 = com.spire.psmodel.ai.common.okio.Deflater.spr_u201C_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         com.spire.presentation.packages.sprpup recoveredValue1 = ((com.spire.psmodel.ai.common.okio.Deflater)(this)).spr_u2046_;
         long recoveredValue2 = ((com.spire.presentation.packages.sprpup)(recoveredValue1)).spr_u244A__u2523_();
         int recoveredValue3 = (recoveredValue2 > 0L ? 1 : recoveredValue2 == 0L ? 0 : -1);
         if (!(recoveredValue3 != 0)) {
            java.lang.NullPointerException recoveredValue7 = new java.lang.NullPointerException((java.lang.String)((com.spire.presentation.packages.sprjaz.spr_u2156__u201C_((java.lang.String)(("|*^#Y;]=\u0018'Y<\u0018-]*Vo[#W<]+"))))));
            throw recoveredValue7;
         }
         return;
      } else {
         com.spire.presentation.packages.sprpup recoveredValue8 = ((com.spire.psmodel.ai.common.okio.Deflater)(this)).spr_u2046_;
         boolean recoveredValue9 = java.lang.Thread.holdsLock((java.lang.Object)(recoveredValue8));
         if (!((recoveredValue9 ? 1 : 0) != 0)) {
            java.lang.AssertionError recoveredValue11 = new java.lang.AssertionError();
            throw recoveredValue11;
         }
         com.spire.presentation.packages.sprpup recoveredValue12 = ((com.spire.psmodel.ai.common.okio.Deflater)(this)).spr_u2046_;
         long recoveredValue13 = ((com.spire.presentation.packages.sprpup)(recoveredValue12)).spr_u244A__u2523_();
         int recoveredValue14 = (recoveredValue13 > 0L ? 1 : recoveredValue13 == 0L ? 0 : -1);
         if (!(recoveredValue14 != 0)) {
            java.lang.NullPointerException recoveredValue18 = new java.lang.NullPointerException((java.lang.String)((com.spire.presentation.packages.sprjaz.spr_u2156__u201C_((java.lang.String)(("|*^#Y;]=\u0018'Y<\u0018-]*Vo[#W<]+"))))));
            throw recoveredValue18;
         }
         return;
      }
   }

   private static native void reset(long arg0);

   private static native void initIDs();

   private static native long init(int arg0, int arg1, boolean arg2);

   private static native void end(long arg0);

   private static native void setDictionary(long arg0, byte[] arg1, int arg2, int arg3);

   private native int deflateBytes(long arg0, byte[] arg1, int arg2, int arg3, int arg4);

   private static native int getAdler(long arg0);
}
