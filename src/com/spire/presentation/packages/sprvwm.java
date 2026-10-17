package com.spire.presentation.packages;

@sprtea
public class sprvwm extends spreen {
   @sprtea
   public sprmgn spr_u201D_;
   private boolean spr_u2031_;

   public sprvwm(spreen spreen, int i) {
      this(spreen, i, 6, false);
   }

   public void spr_u253B__u21A1_/* $VF was: spr┻↡ */(int i) {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprewl.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0004f\u001dz\u001ep\t5\u0002w\u0007p\u000eaW5)p\u000by\fa\bF\u0019g\bt\u0000"));
      }

      if (this.spr_u201D_.spr_u2018_ != null) {
         throw new sprurca(
            sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "'\u001b\u0016S\u0004\u001c\u0001\u0018\u001a\u001d\u0014S\u0011\u0006\u0015\u0015\u0016\u0001S\u001a\u0000S\u0012\u001f\u0001\u0016\u0012\u0017\nS\u0000\u0016\u0007]"
            )
         );
      }

      if (i < 128) {
         String s = sprewl.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0002{JaMw\b5\u001e|\u0001y\u0014;Mn]hMw\u0014a\bfR*M@\u001epMtMw\u0004r\np\u001f5\u000f`\u000bs\bgC");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = i;
         throw new sprurca(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }

      this.spr_u201D_.spr_u203B_ = i;
   }

   public sprvwm(spreen spreen, int i, int j) {
      this(spreen, i, j, false);
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
   }

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) {
      if (this.spr_u2031_) {
         throw new IllegalStateException(
            sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "7\u001a\u0000\u0003\u001c\u0000\u0016\u0017S\u001c\u0011\u0019\u0016\u0010\u0007IS7\u0016\u0015\u001f\u0012\u0007\u0016 \u0007\u0001\u0016\u0012\u001e"
            )
         );
      } else {
         return this.spr_u201D_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, j);
      }
   }

   @Override
   public long spr_u2509__u2502_/* $VF was: spr┉│ */(long i, int j) {
      throw new UnsupportedOperationException();
   }

   public void spr_u2530__u2504_/* $VF was: spr┰┄ */(int i) {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprewl.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0004f\u001dz\u001ep\t5\u0002w\u0007p\u000eaW5)p\u000by\fa\bF\u0019g\bt\u0000"));
      }

      this.spr_u201D_.spr_u2122_ = i;
   }

   public sprvwm(spreen spreen, int i, boolean j) {
      this(spreen, i, 6, (boolean)j);
   }

   @Override
   public void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      if (this.spr_u2031_) {
         throw new IllegalStateException(
            sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "7\u001a\u0000\u0003\u001c\u0000\u0016\u0017S\u001c\u0011\u0019\u0016\u0010\u0007IS7\u0016\u0015\u001f\u0012\u0007\u0016 \u0007\u0001\u0016\u0012\u001e"
            )
         );
      }

      this.spr_u201D_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, i, j);
   }

   @Override
   public boolean spr_u251D__u2502_/* $VF was: spr┝│ */() {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprewl.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0004f\u001dz\u001ep\t5\u0002w\u0007p\u000eaW5)p\u000by\fa\bF\u0019g\bt\u0000"));
      } else {
         return this.spr_u201D_.spr_u203C_.spr_u251D__u2502_/* $VF was: spr┝│ */();
      }
   }

   public int spr_u258C__u2503_/* $VF was: spr▌┃ */() {
      return this.spr_u201D_.spr_u2122_;
   }

   public static byte[] spr_u2476__u2503_/* $VF was: spr⑶┃ */(byte[] abyte) {
      return sprmgn.spr_u2449__u2503_/* $VF was: spr⑉┃ */(abyte, sprvfia.spr_u233A__u222F__uFEFF__u2014_/* $VF was: spr⌺∯﻿— */(sprvwm.class.getName()));
   }

   @Override
   public boolean spr_u2046__u2502_/* $VF was: spr⁆│ */() {
      return false;
   }

   @Override
   public void spr_u25CF__u2501_/* $VF was: spr●━ */(long i) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (!this.spr_u2031_) {
         if (i && this.spr_u201D_ != null) {
            this.spr_u201D_.dispose();
         }

         this.spr_u2031_ = true;
      }
   }

   @Override
   public boolean spr_u201D__u2502_/* $VF was: spr”│ */() {
      if (this.spr_u2031_) {
         throw new IllegalStateException(
            sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "7\u001a\u0000\u0003\u001c\u0000\u0016\u0017S\u001c\u0011\u0019\u0016\u0010\u0007IS7\u0016\u0015\u001f\u0012\u0007\u0016 \u0007\u0001\u0016\u0012\u001e"
            )
         );
      } else {
         return this.spr_u201D_.spr_u203C_.spr_u201D__u2502_/* $VF was: spr”│ */();
      }
   }

   public sprvwm(spreen spreen, int i, int j, boolean k) {
      this.spr_u201D_ = new sprmgn(spreen, i, j, 1951, (boolean)k);
   }

   @Override
   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprewl.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0004f\u001dz\u001ep\t5\u0002w\u0007p\u000eaW5)p\u000by\fa\bF\u0019g\bt\u0000"));
      }

      this.spr_u201D_.spr_u222D__u00AE_/* $VF was: spr∭® */();
   }

   public static byte[] spr_u322F__u20E0__u2503_/* $VF was: spr㈯⃠┃ */(String s) {
      return sprmgn.spr_u2013__u2504_/* $VF was: spr–┄ */(s, sprvfia.spr_u233A__u222F__uFEFF__u2014_/* $VF was: spr⌺∯﻿— */(sprvwm.class.getName()));
   }

   public long spr_u2521__u2504_/* $VF was: spr┡┄ */() {
      return this.spr_u201D_.spr_u2046_.spr_u2019_;
   }

   public void spr_u2328__u2504_/* $VF was: spr⌨┄ */(int i) {
      if (this.spr_u2031_) {
         throw new IllegalStateException(
            sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "7\u001a\u0000\u0003\u001c\u0000\u0016\u0017S\u001c\u0011\u0019\u0016\u0010\u0007IS7\u0016\u0015\u001f\u0012\u0007\u0016 \u0007\u0001\u0016\u0012\u001e"
            )
         );
      }

      this.spr_u201D_.spr_u201D_ = i;
   }

   @Override
   public void spr_u215C__u2501_/* $VF was: spr⅜━ */(long i) {
      throw new UnsupportedOperationException();
   }

   public static byte[] spr_u2042__u2504_/* $VF was: spr⁂┄ */(byte[] abyte) {
      return sprmgn.spr_u251E__u2504_/* $VF was: spr┞┄ */(abyte, sprvfia.spr_u233A__u222F__uFEFF__u2014_/* $VF was: spr⌺∯﻿— */(sprvwm.class.getName()));
   }

   @Override
   public void dispose() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
   }

   public static String spr_u250A__u2503_/* $VF was: spr┊┃ */(byte[] abyte) {
      return sprmgn.spr_u2584__u2503_/* $VF was: spr▄┃ */(abyte, sprvfia.spr_u233A__u222F__uFEFF__u2014_/* $VF was: spr⌺∯﻿— */(sprvwm.class.getName()));
   }

   public long spr_u2019__u2504_/* $VF was: spr’┄ */() {
      return this.spr_u201D_.spr_u2046_.spr_u00AE_;
   }

   public int spr_u3181__u2503_/* $VF was: sprㆁ┃ */() {
      return this.spr_u201D_.spr_u203B_;
   }

   @Override
   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      throw new UnsupportedOperationException();
   }

   @Override
   public long spr_u25A6_/* $VF was: spr▦ */() {
      if (this.spr_u201D_.spr_u00B6_ == 0) {
         return this.spr_u201D_.spr_u2046_.spr_u00AE_;
      } else {
         return this.spr_u201D_.spr_u00B6_ == 1 ? this.spr_u201D_.spr_u2046_.spr_u2019_ : 0L;
      }
   }

   public int spr_u246B__u2504_/* $VF was: spr⑫┄ */() {
      return this.spr_u201D_.spr_u201D_;
   }
}
