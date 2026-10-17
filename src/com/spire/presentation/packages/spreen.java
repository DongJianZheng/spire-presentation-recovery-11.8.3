package com.spire.presentation.packages;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.atomic.AtomicInteger;

@sprrsa
public abstract class spreen implements sprxt {
   public static spreen spr_u2020_ = new sprwyia();
   private sprjiha spr_u2026_;
   private sprhhja spr_u203C_;
   private sprreja spr_u201D_;
   private AtomicInteger spr_u2031_ = new AtomicInteger(0);

   public boolean spr_uFEFF__u2014__u2503_/* $VF was: spr﻿—┃ */() {
      return false;
   }

   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
      sprxcja.spr_u2526__u232C__uFEFF__u2014_/* $VF was: spr┦⌬﻿— */(this);
   }

   public abstract void spr_u25CF__u2501_/* $VF was: spr●━ */(long i);

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2526__u2502_/* $VF was: spr┦│ */(sprmja sprmja) {
      if (sprmja == null) {
         throw new sprkyja(sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000ec\u0016~\fB\nc\u001a|\u001b"));
      }

      if (this.spr_u201D_ == null) {
         throw new sprquha(
            sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "#R\u0012S\u0003IFO\u000e^Fr'H\u001fU\u0005i\u0003H\u0013W\u0012\u001b\tY\f^\u0005OF_\u000f_FU\tOFX\tV\u0003\u001b\u0000I\tVFO\u000e^FX\tI\u0014^\u0015K\tU\u0002R\b\\FZ\u0015B\bXFV\u0003O\u000eT\u0002\u001b\tUFO\u000eR\u0015\u001b\u0012B\u0016^J\u001b\tIF~\b_1I\u000fO\u0003\u001b\u0011Z\u0015\u001b\u0005Z\nW\u0003_FV\u0013W\u0012R\u0016W\u0003\u001b\u0012R\u000b^\u0015\u001b\u0011R\u0012SFO\u000e^FH\u0007V\u0003\u001b/z\u0015B\bX4^\u0015N\nOH"
            )
         );
      }

      try {
         this.spr_u201D_.spr_u25A0__u2502_/* $VF was: spr■│ */(sprmja);
      } catch (Throwable throwable) {
         this.spr_u201D_ = null;
         this.spr_u2026_.spr_u2247__u21C7__uFEFF__u2014_/* $VF was: spr≇⇇﻿— */();
         this.spr_u2589__u2502_/* $VF was: spr▉│ */(this.spr_u2031_.decrementAndGet());
         throw throwable;
      }

      this.spr_u201D_ = null;
      this.spr_u2026_.spr_u2247__u21C7__uFEFF__u2014_/* $VF was: spr≇⇇﻿— */();
      this.spr_u2589__u2502_/* $VF was: spr▉│ */(this.spr_u2031_.decrementAndGet());
   }

   public abstract boolean spr_u251D__u2502_/* $VF was: spr┝│ */();

   public void spr_u00AE__u2503_/* $VF was: spr®┃ */(byte i) {
      byte[] abyte1 = new byte[1];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = (byte)i;
      this.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, 1);
   }

   public abstract void spr_u222D__u00AE_/* $VF was: spr∭® */();

   public void spr_u25A1__u2501_/* $VF was: spr□━ */(int i) {
      throw new spreica(
         sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "D\u0006}\n\u007f\u001ad\u001c0\u000eb\n0\u0001\u007f\u001b0\u001ce\u001f`\u0000b\u001bu\u000b0\u0000~Od\u0007y\u001c0\u001cd\u001du\u000e}A"
         )
      );
   }

   public static InputStream spr_u201C__u2502_/* $VF was: spr“│ */(spreen spreen) {
      return spreen == null ? null : spreen.spr_u2541__u2502_/* $VF was: spr╁│ */();
   }

   public sprmja spr_u2592__u2501_/* $VF was: spr▒━ */(byte[] abyte, int i, int j, sprljda sprljda, Object object) {
      if (!this.spr_u201D__u2502_/* $VF was: spr”│ */()) {
         throw new sprmmia(sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u0012I\u0003Z\u000b\u001b\u0002T\u0003HFU\tOFH\u0013K\u0016T\u0014OFL\u0014R\u0012R\b\\H"));
      }

      this.spr_u2031_.incrementAndGet();
      sproaja sproaja = new sproaja(this);
      spreen spreen;
      if (this.spr_u2026_ == null) {
         synchronized (this) {
            if (this.spr_u2026_ == null) {
               this.spr_u2026_ = new sprjiha(true);
            }
         }

         spreen = this;
      } else {
         spreen = this;
      }

      spreen.spr_u2026_.spr_u2446__u21C7__uFEFF__u2014_/* $VF was: spr⑆⇇﻿— */();
      this.spr_u201D_ = sproaja;
      return sproaja.spr_u2154__u2326__uFEFF__u2014_/* $VF was: spr⅔⌦﻿— */(abyte, i, j, sprljda, object);
   }

   public abstract long spr_u2509__u2502_/* $VF was: spr┉│ */(long i, int j);

   public static spreen spr_u25A8__u2502_/* $VF was: spr▨│ */(spreen spreen) {
      return new sprkcja(spreen);
   }

   public abstract int spr_u2586__u00AC_/* $VF was: spr▆¬ */(@sprbqa @sprkua byte[] abyte, int i, int j);

   public abstract void spr_u215C__u2501_/* $VF was: spr⅜━ */(long i);

   public abstract long spr_u25A6_/* $VF was: spr▦ */();

   @Override
   public void dispose() {
      this.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   public abstract boolean spr_u2046__u2502_/* $VF was: spr⁆│ */();

   public sprmja spr_u2582__u2502_/* $VF was: spr▂│ */(@sprbqa @sprkua byte[] abyte, int i, int j, sprljda sprljda, Object object) {
      if (!this.spr_u251D__u2502_/* $VF was: spr┝│ */()) {
         throw new sprmmia(sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u001bb\nq\u00020\u000b\u007f\ncO~\u0000dOc\u001a`\u001f\u007f\u001ddOb\nq\u000by\u0001wA"));
      }

      this.spr_u2031_.incrementAndGet();
      sprtfja sprtfja = new sprtfja(this);
      spreen spreen;
      if (this.spr_u2026_ == null) {
         synchronized (this) {
            if (this.spr_u2026_ == null) {
               this.spr_u2026_ = new sprjiha(true);
            }
         }

         spreen = this;
      } else {
         spreen = this;
      }

      spreen.spr_u2026_.spr_u2446__u21C7__uFEFF__u2014_/* $VF was: spr⑆⇇﻿— */();
      this.spr_u203C_ = sprtfja;
      return sprtfja.spr_u2154__u2326__uFEFF__u2014_/* $VF was: spr⅔⌦﻿— */(abyte, i, j, sprljda, object);
   }

   public abstract void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j);

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int spr_u2590__u2502_/* $VF was: spr▐│ */(sprmja sprmja) {
      if (sprmja == null) {
         throw new sprkyja(sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007H\u001fU\u0005i\u0003H\u0013W\u0012"));
      }

      if (this.spr_u203C_ == null) {
         throw new sprquha(
            sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "U\u0006d\u0007u\u001d0\u001bx\n0&Q\u001ci\u0001s=u\u001ce\u0003dO\u007f\rz\ns\u001b0\u000by\u000b0\u0001\u007f\u001b0\f\u007f\u0002uOv\u001d\u007f\u00020\u001bx\n0\f\u007f\u001db\nc\u001f\u007f\u0001t\u0006~\b0\u000ec\u0016~\f0\u0002u\u001bx\u0000tO\u007f\u00010\u001bx\u0006cOd\u0016`\n<O\u007f\u001d0*~\u000bB\nq\u000b0\u0018q\u001c0\fq\u0003|\ntO}\u001a|\u001by\u001f|\n0\u001by\u0002u\u001c0\u0018y\u001bxOd\u0007uOc\u000e}\n0&Q\u001ci\u0001s=u\u001ce\u0003dA"
            )
         );
      }

      int i = -1;

      try {
         i = this.spr_u203C_.spr_u25A0__u2502_/* $VF was: spr■│ */(sprmja);
      } catch (Throwable throwable) {
         this.spr_u203C_ = null;
         this.spr_u2026_.spr_u2247__u21C7__uFEFF__u2014_/* $VF was: spr≇⇇﻿— */();
         this.spr_u2589__u2502_/* $VF was: spr▉│ */(this.spr_u2031_.decrementAndGet());
         throw throwable;
      }

      this.spr_u203C_ = null;
      this.spr_u2026_.spr_u2247__u21C7__uFEFF__u2014_/* $VF was: spr≇⇇﻿— */();
      this.spr_u2589__u2502_/* $VF was: spr▉│ */(this.spr_u2031_.decrementAndGet());
      return i;
   }

   public int spr_u2501__u00A9_/* $VF was: spr━© */() {
      byte[] abyte1 = new byte[1];
      boolean flag = true;
      byte[] abyte = abyte1;
      return this.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, 1) == 1 ? abyte[0] & 0xFF : -1;
   }

   public OutputStream spr_u2593__u2502_/* $VF was: spr▓│ */() {
      return new spriuda(this);
   }

   public InputStream spr_u2541__u2502_/* $VF was: spr╁│ */() {
      return new sprwsda(this);
   }

   public int spr_u232E__u2502_/* $VF was: spr⌮│ */() {
      throw new spreica(
         sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "o\u000fV\u0003T\u0013O\u0015\u001b\u0007I\u0003\u001b\bT\u0012\u001b\u0015N\u0016K\tI\u0012^\u0002\u001b\tUFO\u000eR\u0015\u001b\u0015O\u0014^\u0007VH"
         )
      );
   }

   public int spr_u2449__u2502_/* $VF was: spr⑉│ */() {
      throw new spreica(
         sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "D\u0006}\n\u007f\u001ad\u001c0\u000eb\n0\u0001\u007f\u001b0\u001ce\u001f`\u0000b\u001bu\u000b0\u0000~Od\u0007y\u001c0\u001cd\u001du\u000e}A"
         )
      );
   }

   public static spreen spr_u2591__u2501_/* $VF was: spr░━ */(InputStream inputstream) {
      return inputstream == null ? null : sprqlca.spr_u2153__u2157_/* $VF was: spr⅓⅗ */(inputstream);
   }

   public void spr_u2022__u2502_/* $VF was: spr•│ */(int i) {
      throw new spreica(
         sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "o\u000fV\u0003T\u0013O\u0015\u001b\u0007I\u0003\u001b\bT\u0012\u001b\u0015N\u0016K\tI\u0012^\u0002\u001b\tUFO\u000eR\u0015\u001b\u0015O\u0014^\u0007VH"
         )
      );
   }

   public abstract boolean spr_u201D__u2502_/* $VF was: spr”│ */();

   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (i && this.spr_u2026_ != null) {
         this.spr_u2589__u2502_/* $VF was: spr▉│ */(this.spr_u2031_.decrementAndGet());
      }
   }

   public abstract long spr_u2031__u2013_/* $VF was: spr‱– */();

   private void spr_u2589__u2502_/* $VF was: spr▉│ */(int count) {
      if (this.spr_u2026_ != null && count == 0) {
         this.spr_u2026_.spr_u222C__uFEFF__u2014_();
         this.spr_u2026_ = null;
      }
   }
}
