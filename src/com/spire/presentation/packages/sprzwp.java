package com.spire.presentation.packages;

import com.spire.psmodel.ai.common.okio.Deflater;
import java.io.IOException;
import java.util.List;

public final class sprzwp implements sprtja {
   private boolean spr_u2020_;
   private final sprhla spr_u2026_;
   private final sprhrp spr_u203C_;
   private final boolean spr_u201D_;
   private final sprhla spr_u2031_;

   public void spr_u25A8__u2536_/* $VF was: spr▨┶ */(int i, int j, sprhrp sprhrp, int k) throws IOException {
      if (this.spr_u2020_) {
         throw new IOException(sprmis.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b0\u0007/\r8"));
      }

      if (k > 16777215L) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprkaq.spr_u2156__u201C_/* $VF was: spr⅖“ */(")K.T*F;V F#X=^*9\u0002x\u00179\u001cp\u0015|Op\u001c9^/\"p\r#O"))
               .append(k)
               .toString()
         );
      }

      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(i & 2147483647);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */((j & 0xFF) << 24 | k & 16777215);
      if (k > 0) {
         this.spr_u2031_.spr_u00A7__u2122_/* $VF was: spr§™ */(sprhrp, k);
      }
   }

   @Override
   public synchronized void spr_u222D__u00AE_/* $VF was: spr∭® */() throws IOException {
      if (this.spr_u2020_) {
         throw new IOException(sprmis.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b0\u0007/\r8"));
      }

      this.spr_u2031_.flush();
   }

   @Override
   public synchronized void spr_u2506__u00AE_/* $VF was: spr┆® */(int i, List<sprstp> list) throws IOException {
      if (this.spr_u2020_) {
         throw new IOException(sprkaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0003v\u001c|\u000b"));
      }

      this.spr_u215D__u2536_/* $VF was: spr⅝┶ */(list);
      byte b0 = 0;
      byte b1 = 8;
      int j = (int)(this.spr_u203C_.spr_u2339_/* $VF was: spr⌹ */() + 4L);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(-2147287040 | b1 & 65535);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */((b0 & 255) << 24 | j & 16777215);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(i & 2147483647);
      this.spr_u2031_.spr_u2579__u00AE_/* $VF was: spr╹® */(this.spr_u203C_);
   }

   @Override
   public int spr_u2021__u2122_/* $VF was: spr‡™ */() {
      return 16383;
   }

   @Override
   public synchronized void spr_u215E__u00AE_/* $VF was: spr⅞® */(int i, long j) throws IOException {
      if (this.spr_u2020_) {
         throw new IOException(sprmis.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b0\u0007/\r8"));
      }

      if (j != 0L && j <= 2147483647L) {
         byte b0 = 9;
         byte b1 = 0;
         byte b2 = 8;
         this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(-2147287040 | b0 & 65535);
         this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */((b1 & 255) << 24 | b2 & 16777215);
         this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(i);
         this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */((int)j);
         this.spr_u2031_.flush();
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprkaq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "n\u0006w\u000bv\u0018J\u0006c\nP\u0001z\u001d|\u0002|\u0001mOt\u001aj\u001b9\r|O{\nm\u0018|\nwO(Ox\u0001}O)\u0017.\t\u007f\t\u007f\t\u007f\t#O"
                  )
               )
               .append(j)
               .toString()
         );
      }
   }

   @Override
   public synchronized void spr_u2590__u00AE_/* $VF was: spr▐® */(sprzqp sprzqp) throws IOException {
      if (this.spr_u2020_) {
         throw new IOException(sprmis.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b0\u0007/\r8"));
      }

      byte b0 = 4;
      byte b1 = 0;
      int i = sprzqp.spr_u2339_/* $VF was: spr⌹ */();
      int j = 4 + i * 8;
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(-2147287040 | b0 & 65535);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */((b1 & 255) << 24 | j & 16777215);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(i);
      int k = 0;

      for (int i1 = k; i1 <= 10; i1 = ++k) {
         if (sprzqp.spr_u233B__u21C6_/* $VF was: spr⌻⇆ */(k)) {
            int l = sprzqp.spr_u3180__u2536_/* $VF was: sprㆀ┶ */(k);
            this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */((l & 0xFF) << 24 | k & 16777215);
            this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(sprzqp.spr_u2534_/* $VF was: spr┴ */(k));
         }
      }

      this.spr_u2031_.flush();
   }

   @Override
   public synchronized void spr_u2586__u00A9_/* $VF was: spr▆© */() {
   }

   @Override
   public synchronized void spr_u258F__u00A9_/* $VF was: spr▏© */(boolean i, boolean j, int k, int l, List<sprstp> list) throws IOException {
      if (this.spr_u2020_) {
         throw new IOException(sprkaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0003v\u001c|\u000b"));
      }

      this.spr_u215D__u2536_/* $VF was: spr⅝┶ */(list);
      int i1 = (int)(10L + this.spr_u203C_.spr_u2339_/* $VF was: spr⌹ */());
      byte b0 = 1;
      byte b2;
      boolean flag;
      if (i) {
         b2 = 1;
         flag = (boolean)j;
      } else {
         b2 = 0;
         flag = (boolean)j;
      }

      int j1 = b2 | (flag ? 2 : 0);
      byte b1 = 0;
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(-2147287040 | b0 & 65535);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */((j1 & 0xFF) << 24 | i1 & 16777215);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(k & 2147483647);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(l & 2147483647);
      this.spr_u2031_.spr_u2022__u00AE_/* $VF was: spr•® */((b1 & 7) << 13 | (b1 & 31) << 8 | b1 & 255);
      this.spr_u2031_.spr_u2579__u00AE_/* $VF was: spr╹® */(this.spr_u203C_);
      this.spr_u2031_.flush();
   }

   @Override
   public void spr_u215C__u00AE_/* $VF was: spr⅜® */(sprzqp sprzqp) {
   }

   @Override
   public synchronized void spr_u00A7__u00AE_/* $VF was: spr§® */(boolean i, int j, List<sprstp> list) throws IOException {
      if (this.spr_u2020_) {
         throw new IOException(sprmis.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b0\u0007/\r8"));
      }

      this.spr_u215D__u2536_/* $VF was: spr⅝┶ */(list);
      byte b0 = 2;
      int k = i ? 1 : 0;
      int l = (int)(this.spr_u203C_.spr_u2339_/* $VF was: spr⌹ */() + 4L);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(-2147287040 | b0 & 65535);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */((k & 0xFF) << 24 | l & 16777215);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(j & 2147483647);
      this.spr_u2031_.spr_u2579__u00AE_/* $VF was: spr╹® */(this.spr_u203C_);
      this.spr_u2031_.flush();
   }

   @Override
   public synchronized void spr_u258B__u00AE_/* $VF was: spr▋® */(int i, sprmrp sprmrp, byte[] abyte) throws IOException {
      if (this.spr_u2020_) {
         throw new IOException(sprkaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0003v\u001c|\u000b"));
      }

      if (sprmrp.spr_u00AC_ == -1) {
         throw new IllegalArgumentException(sprmis.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r.\u001a3\u001a\u001f\u00078\rr\u001b,\f%/3)+\t%+3\f9HaU|Em"));
      }

      byte b0 = 7;
      byte b1 = 0;
      byte b2 = 8;
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(-2147287040 | b0 & 65535);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */((b1 & 255) << 24 | b2 & 16777215);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(i);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(sprmrp.spr_u00AC_);
      this.spr_u2031_.flush();
   }

   @Override
   public synchronized void close() throws IOException {
      this.spr_u2020_ = true;
      sprtpp.spr_u2544__u2535_/* $VF was: spr╄┵ */(this.spr_u2031_, this.spr_u2026_);
   }

   @Override
   public synchronized void spr_u25D0__u00A9_/* $VF was: spr◐© */(boolean i, int j, sprhrp sprhrp, int k) throws IOException {
      int l = i ? 1 : 0;
      this.spr_u25A8__u2536_/* $VF was: spr▨┶ */(j, l, sprhrp, k);
   }

   @Override
   public synchronized void spr_u2020__u00AE_/* $VF was: spr†® */(boolean i, int j, int k) throws IOException {
      if (this.spr_u2020_) {
         throw new IOException(sprkaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0003v\u001c|\u000b"));
      }

      boolean flag = this.spr_u201D_ != ((j & 1) == 1);
      if (i != flag) {
         throw new IllegalArgumentException(sprmis.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018=\u00110\u0007=\f|IaH.\r,\u0004%"));
      }

      byte b0 = 6;
      byte b1 = 0;
      byte b2 = 4;
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(-2147287040 | b0 & 65535);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */((b1 & 255) << 24 | b2 & 16777215);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(j);
      this.spr_u2031_.flush();
   }

   public sprzwp(sprhla sprhla, boolean i) {
      this.spr_u2031_ = sprhla;
      this.spr_u201D_ = (boolean)i;
      Deflater deflater;
      (deflater = new Deflater()).spr_u244A__u2503_/* $VF was: spr⑊┃ */(sprfrp.spr_u00AE_);
      this.spr_u203C_ = new sprhrp();
      this.spr_u2026_ = sprvwp.spr_u2595__u252B_/* $VF was: spr▕┫ */(new sprivp(this.spr_u203C_, deflater));
   }

   @Override
   public void spr_u2555__u00AE_/* $VF was: spr╕® */(int i, int j, List<sprstp> list) throws IOException {
   }

   @Override
   public synchronized void spr_u2581__u00A9_/* $VF was: spr▁© */(int i, sprmrp sprmrp) throws IOException {
      if (this.spr_u2020_) {
         throw new IOException(sprkaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0003v\u001c|\u000b"));
      }

      if (sprmrp.spr_u2031_ == -1) {
         throw new IllegalArgumentException();
      }

      byte b0 = 0;
      byte b1 = 3;
      byte b2 = 8;
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(-2147287040 | b1 & 65535);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */((b0 & 255) << 24 | b2 & 16777215);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(i & 2147483647);
      this.spr_u2031_.spr_u2536__u00AE_/* $VF was: spr┶® */(sprmrp.spr_u2031_);
      this.spr_u2031_.flush();
   }

   private void spr_u215D__u2536_(List<sprstp> arg0) throws IOException {
      this.spr_u2026_.spr_u2536__u00AE_(arg0.size());
      int var2 = 0;
      int var3 = arg0.size();

      for(int var10000 = var2; var10000 < var3; var10000 = var2) {
         sprvrp var4 = ((sprstp)arg0.get(var2)).spr_u00B6_;
         this.spr_u2026_.spr_u2536__u00AE_(var4.spr_u2339_());
         this.spr_u2026_.spr_u00AE__u00AE_(var4);
         sprvrp var5 = ((sprstp)arg0.get(var2)).spr_u00A9_;
         this.spr_u2026_.spr_u2536__u00AE_(var5.spr_u2339_());
         ++var2;
         this.spr_u2026_.spr_u00AE__u00AE_(var5);
      }

      this.spr_u2026_.flush();
   }
}
