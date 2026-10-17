package com.spire.presentation.packages;

import javax.print.PrintService;

@sprrsa
public class sprjhq implements sprkq, Cloneable {
   private PrintService spr_u2023_;
   private sprljq spr_u2013_;
   private int spr_uFEFF__u2014_;
   private int spr_u00AC_;
   private spryiia spr_uFE3B_;
   private sprjwja spr_u203B_;
   private int spr_u00A7_;
   private short spr_u2046_;
   private boolean spr_u2122_;
   private int spr_u2021_;
   private String spr_u2022_;
   private sprwgka spr_u00AE_;
   private boolean spr_u00A9_;
   private int spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   private String spr_u2018_ = sprjpfa.spr_u2326__u2021__uFEFF__u2014_/* $VF was: spr⌦‡﻿— */();
   private boolean spr_u2020_;
   private sprseka spr_u2026_;
   private boolean spr_u203C_;
   private int spr_u201D_;
   private boolean spr_u2031_;

   public boolean spr_u2021__u252F_/* $VF was: spr‡┯ */() {
      return this.spr_u2031_;
   }

   public void setMaximumPage(int i) {
      if (i < 0) {
         throw new sprquha(
            sprecia.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "??\u000ew\u001d6\u0007\"\u000ew\u00041K#\u00032K\u001a\n/\u0002:\u001e:;6\f2K'\u00198\u001b2\u0019#\u0012w\u0002$K;\u000e$\u0018w\u001f?\n9K-\u000e%\u0004"
            )
         );
      }

      this.spr_u201C_ = i;
   }

   public void setMinimumPage(int i) {
      if (i < 0) {
         throw new sprquha(
            sprxvr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "9U\b\u001d\u001b\\\u0001H\b\u001d\u0002[MI\u0005XMp\fE\u0004P\u0018P=\\\nXMM\u001fR\u001dX\u001fI\u0014\u001d\u0004NMQ\bN\u001e\u001d\u0019U\fSMG\bO\u0002"
            )
         );
      }

      this.spr_u201D_ = i;
   }

   public sprljq spr_u258E__u2530_/* $VF was: spr▎┰ */() {
      return this.spr_u2013_;
   }

   public void setFromPage(int i) {
      if (i < 0) {
         throw new sprquha(
            sprecia.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0003\u00032K!\n;\u001e2K8\rw\u001f?\u000ew-%\u0004:;6\f2K'\u00198\u001b2\u0019#\u0012w\u0002$K;\u000e$\u0018w\u001f?\n9K-\u000e%\u0004"
            )
         );
      }

      this.spr_u2019_ = i;
   }

   public sprjhq() {
      this.spr_u2023_ = sprjpfa.spr_u2524_/* $VF was: spr┤ */(this.spr_u2018_);
      this.spr_u3004__u2530_/* $VF was: spr〄┰ */();
      sprtvfa.spr_u2026__u201D__uFEFF__u2014_/* $VF was: spr…”﻿— */(this.spr_u2023_).spr_u215F__u201D__uFEFF__u2014_/* $VF was: spr⅟”﻿— */(this);
      this.spr_u2013_ = sprqzja.spr_u233E__u2449__uFEFF__u2014_/* $VF was: spr⌾⑉﻿— */(this, this.spr_u2023_).spr_u233B__u244A__uFEFF__u2014_/* $VF was: spr⌻⑊﻿— */().spr_u2591__u2449__uFEFF__u2014_/* $VF was: spr░⑉﻿— */();
   }

   public String getPrinterName() {
      return this.spr_u2018_;
   }

   public int getPrintRange() {
      return this.spr_u2021_;
   }

   public void setPrinterName(String s) {
      if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2018_, s)) {
         this.spr_u2018_ = s;
         String s1 = this.getPrintFileName();
         boolean flag = this.spr_u2122__u252F_/* $VF was: spr™┯ */();
         short short1 = this.getCopies();
         int i = this.getFromPage();
         int j = this.getToPage();

         try {
            sprtvfa.spr_u250E__u201D__uFEFF__u2014_/* $VF was: spr┎”﻿— */(this.spr_u2018_).spr_u215F__u201D__uFEFF__u2014_/* $VF was: spr⅟”﻿— */(this);
            this.spr_u2013_ = sprqzja.spr_u233E__u2449__uFEFF__u2014_/* $VF was: spr⌾⑉﻿— */(this, this.spr_u2023_).spr_u233B__u244A__uFEFF__u2014_/* $VF was: spr⌻⑊﻿— */().spr_u2591__u2449__uFEFF__u2014_/* $VF was: spr░⑉﻿— */();
            this.spr_u2022_ = s1;
            this.spr_u2122_ = flag;
            this.spr_u2046_ = short1;
            this.spr_u2019_ = i;
            this.spr_u00B6_ = j;
         } catch (Exception exception) {
         }
      }
   }

   public void setPrintRange(int i) {
      if (i != 0 && i != 1 && i != 2) {
         throw new sprutja(
            sprxvr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "i\u0005XMK\fQ\u0018XMR\u000b\u001d\u0019U\b\u001d=O\u0004S\u0019o\fS\nXMM\u001fR\u001dX\u001fI\u0014\u001d\u0004NMS\u0002IMR\u0003XMR\u000b\u001d\u0019U\b\u001d=O\u0004S\u0019o\fS\nXMK\fQ\u0018X\u001e"
            )
         );
      }

      this.spr_u2021_ = i;
   }

   public int spr_u2522__u252F_/* $VF was: spr┢┯ */() {
      return this.spr_uFEFF__u2014_;
   }

   public void setToPage(int i) {
      if (i < 0) {
         throw new sprquha(
            sprecia.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0003\u00032K!\n;\u001e2K8\rw\u001f?\u000ew?8;6\f2K'\u00198\u001b2\u0019#\u0012w\u0002$K;\u000e$\u0018w\u001f?\n9K-\u000e%\u0004"
            )
         );
      }

      this.spr_u00B6_ = i;
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      return super.clone();
   }

   public int getFromPage() {
      return this.spr_u2019_;
   }

   public sprfrja spr_u2524__u252F_/* $VF was: spr┤┯ */(boolean i) {
      throw new sprrdia();
   }

   public sprfrja spr_u21A0__u252F_/* $VF was: spr↠┯ */() {
      throw new sprrdia();
   }

   public static sprfgka spr_u2023__u252F_/* $VF was: spr‣┯ */() {
      return new sprfgka(sprjpfa.spr_u2023__u252F_/* $VF was: spr‣┯ */());
   }

   public short getCopies() {
      return this.spr_u2046_;
   }

   public void setCopies(short i) {
      if (i < 0) {
         throw new sprquha(
            sprxvr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "9U\b\u001d\u001b\\\u0001H\b\u001d\u0002[MI\u0005XM~\u0002M\u0004X\u001e\u001d\u001dO\u0002M\bO\u0019DMT\u001e\u001d\u0001X\u001eNMI\u0005\\\u0003\u001d\u0017X\u001fRC"
            )
         );
      }

      this.spr_u2046_ = (short)i;
   }

   public int spr_u2122__u252E_/* $VF was: spr™┮ */() {
      return this.spr_u00A7_;
   }

   public sprfrja spr_u257C__u2530_/* $VF was: spr╼┰ */(sprljq sprljq, boolean i) {
      throw new sprrdia();
   }

   public void spr_u2536__u252F_/* $VF was: spr┶┯ */(boolean i) {
      this.spr_u2122_ = (boolean)i;
   }

   public boolean spr_u2046__u2026_/* $VF was: spr⁆… */() {
      return sprjpfa.spr_u2243__u2021__uFEFF__u2014_/* $VF was: spr≃‡﻿— */(this.spr_u2018_);
   }

   public void spr_u2539__u252F_/* $VF was: spr┹┯ */(sprwgka sprwgka) {
      this.spr_u00AE_ = sprwgka;
   }

   @Override
   public String toString() {
      Object[] aobject = new Object[18];
      boolean flag = true;
      aobject[0] = sprecia.spr_u2156__u201C_/* $VF was: spr⅖“ */(";%\u00029\u001f2\u0019w0\u0007\u0019>\u0005#\u000e%82\u001f#\u00029\f$K");
      aobject[1] = this.spr_u2018_;
      aobject[2] = sprxvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d.R\u001dT\bNP");
      aobject[3] = this.spr_u2046_;
      aobject[4] = sprecia.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u0014\u0004;\u00076\u001f2V");
      aobject[5] = this.spr_u2122_;
      aobject[6] = sprxvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d)H\u001dQ\bEP");
      aobject[7] = this.spr_u2020_;
      aobject[8] = sprecia.spr_u2156__u201C_/* $VF was: spr⅖“ */("w-%\u0004:;6\f2V");
      aobject[9] = this.spr_u2019_;
      aobject[10] = sprxvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d!\\\u0003Y\u001e^\fM\b|\u0003Z\u0001XP");
      aobject[11] = this.spr_u00AC_;
      aobject[12] = sprecia.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u001a\n/\u0002:\u001e:(8\u001b>\u000e$V");
      aobject[13] = this.spr_uFEFF__u2014_;
      aobject[14] = sprxvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d\"H\u0019M\u0018I=R\u001fIP");
      aobject[15] = sprecia.spr_u2156__u201C_/* $VF was: spr⅖“ */("w?8;6\f2V");
      aobject[16] = this.spr_u00B6_;
      aobject[17] = "]";
      return sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject);
   }

   public int getMaximumPage() {
      return this.spr_u201C_;
   }

   public boolean spr_u2588__u2530_/* $VF was: spr█┰ */(sprgmja sprgmja) {
      throw new sprrdia();
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new RuntimeException(clonenotsupportedexception);
      }
   }

   public sprjwja spr_u2103__u252F_/* $VF was: spr℃┯ */() {
      if (!this.spr_u2046__u2026_/* $VF was: spr⁆… */()) {
         throw new sprobka(this);
      } else {
         return this.spr_u203B_;
      }
   }

   public sprmvfa spr_u2476__u252F_/* $VF was: spr⑶┯ */(sprljq sprljq) {
      return new sprmvfa(this.spr_u2023_);
   }

   public int getMinimumPage() {
      return this.spr_u201D_;
   }

   public void spr_u232C__u252F_/* $VF was: spr⌬┯ */(int i) {
      this.spr_uFEFF__u2014_ = i;
   }

   public sprwgka spr_u224B__u252F_/* $VF was: spr≋┯ */() {
      if (!this.spr_u2046__u2026_/* $VF was: spr⁆… */()) {
         throw new sprobka(this);
      } else {
         return this.spr_u00AE_;
      }
   }

   public int spr_u250D__u252F_/* $VF was: spr┍┯ */() {
      return this.spr_u00AC_;
   }

   public void spr_u2517__u252F_/* $VF was: spr┗┯ */(sprjwja sprjwja) {
      this.spr_u203B_ = sprjwja;
   }

   public boolean spr_u233B__u252F_/* $VF was: spr⌻┯ */() {
      return this.spr_u2020_;
   }

   public String getPrintFileName() {
      return this.spr_u2022_;
   }

   public void spr_u257A__u2530_/* $VF was: spr╺┰ */(int i) {
      this.spr_u00A7_ = i;
   }

   public boolean spr_u2122__u252F_/* $VF was: spr™┯ */() {
      return this.spr_u2122_;
   }

   public boolean spr_u215B__u2530_/* $VF was: spr⅛┰ */() {
      return sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2018_, sprjpfa.spr_u2326__u2021__uFEFF__u2014_/* $VF was: spr⌦‡﻿— */());
   }

   public void setPrintFileName(String s) {
      this.spr_u2022_ = s;
   }

   public boolean spr_u3028__u252F_/* $VF was: spr〨┯ */() {
      return this.spr_u00A9_;
   }

   public sprfrja spr_u2589__u2530_/* $VF was: spr▉┰ */(sprljq sprljq) {
      throw new sprrdia();
   }

   public int getToPage() {
      return this.spr_u00B6_;
   }

   public void spr_u21AE__u252F_/* $VF was: spr↮┯ */(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   public void setPrintToFile(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public void spr_u201C__u252F_/* $VF was: spr“┯ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public sprseka spr_u232E__u252F_/* $VF was: spr⌮┯ */() {
      if (!this.spr_u2046__u2026_/* $VF was: spr⁆… */()) {
         throw new sprobka(this);
      } else {
         return this.spr_u2026_;
      }
   }

   public sprixja spr_u2328__u252F_/* $VF was: spr⌨┯ */() {
      return this.spr_u203B_ != null && this.spr_u203B_.size() > 0 ? this.spr_u203B_.spr_u232C__u00A9_/* $VF was: spr⌬© */(0) : new sprixja(200, 200, -3);
   }

   public boolean spr_u3181__u252F_/* $VF was: sprㆁ┯ */(sprclja sprclja) {
      throw new sprrdia();
   }

   public boolean spr_u2525__u252F_/* $VF was: spr┥┯ */() {
      return true;
   }

   public PrintService spr_u2515__u252F_/* $VF was: spr┕┯ */() {
      return this.spr_u2023_;
   }

   public void spr_u00B6__u252E_/* $VF was: spr¶┮ */(sprseka sprseka) {
      this.spr_u2026_ = sprseka;
   }

   public boolean spr_u233E__u252F_/* $VF was: spr⌾┯ */() {
      return this.spr_u203C_;
   }

   private void spr_u3004__u2530_/* $VF was: spr〄┰ */() {
      this.spr_u203B_ = null;
      this.spr_u00AE_ = null;
      this.spr_u2026_ = null;
      this.spr_u2013_ = null;
      this.spr_u201D_ = 1;
      this.spr_u2019_ = 1;
      this.spr_u201C_ = 9999;
      this.spr_u00B6_ = 9999;
      this.spr_u2046_ = 1;
      this.spr_u2122_ = true;
   }
}
