package com.spire.presentation.packages;

public final class sprmfy extends sprwmx {
   private static int[] spr_u203C_;
   private sprafy spr_u201D_;
   private long spr_u2031_ = 2L;

   static {
      int[] aint = new int[14];
      boolean flag = true;
      aint[0] = 1000;
      aint[1] = Integer.MAX_VALUE;
      aint[2] = 1016;
      aint[3] = Integer.MAX_VALUE;
      aint[4] = 1006;
      aint[5] = Integer.MAX_VALUE;
      aint[6] = 1008;
      aint[7] = Integer.MAX_VALUE;
      aint[8] = 4113;
      aint[9] = 0;
      aint[10] = 6002;
      aint[11] = 1;
      aint[12] = 4085;
      aint[13] = 2;
      spr_u203C_ = aint;
   }

   public spryay spr_u3020__u2587_/* $VF was: spr〠▇ */() {
      return (spryay)this.spr_u2122__u2556_/* $VF was: spr™╖ */(4041);
   }

   public long spr_u2018__u2588_/* $VF was: spr‘█ */() throws Exception {
      return this.spr_u00A7__u2587_/* $VF was: spr§▇ */().spr_u2533__u2587_/* $VF was: spr┳▇ */(this.spr_u251F__u2556_/* $VF was: spr┟╖ */());
   }

   public int spr_u25CF__u2587_/* $VF was: spr●▇ */() throws Exception {
      int i = -1;

      int a;
      for (int k = a = 0; k < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); k = a) {
         if ((((sprppx)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2583_/* $VF was: spr▃ */() & 65535) == 4085) {
            return i;
         }

         if (a == 0) {
            i = 0;
         }

         int l = ((sprppx)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u222B__u2518_/* $VF was: spr∫┘ */();
         a++;
         i += l + 8;
      }

      return i;
   }

   public sprafy spr_u215B__u2587_/* $VF was: spr⅛▇ */() {
      if (this.spr_u201D_ != null) {
         return this.spr_u201D_;
      }

      this.spr_u201D_ = (sprafy)this.spr_u2122__u2556_/* $VF was: spr™╖ */(1000);
      if (this.spr_u201D_ == null && this.spr_u3180__u2584_/* $VF was: sprㆀ▄ */()) {
         this.spr_u201D_ = new sprafy();
         this.spr_u201D_.spr_u2587__u2584_/* $VF was: spr▇▄ */(true);
         this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u2328__u00A9_/* $VF was: spr⌨© */(0, this.spr_u201D_);
         this.spr_u201D_.spr_u00B6__u2122_/* $VF was: spr¶™ */(1L);
         this.spr_u201D_.spr_u2523__u2013_/* $VF was: spr┣– */();
      }

      return this.spr_u201D_;
   }

   public sprmfy(sprvrx sprvrx) {
      this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u2500__u2584_/* $VF was: spr─▄ */(sprvrx);
   }

   public sprvrx spr_u246B__u2587_/* $VF was: spr⑫▇ */() {
      sprvrx sprvrx = new sprvrx();

      int a;
      for (int j = a = 0; j < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); j = ++a) {
         sproey ax;
         if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a), sproey.class)) != null) {
            sprvrx.add(ax);
         }
      }

      return sprvrx;
   }

   public sproey spr_u2247__u2588_/* $VF was: spr≇█ */(long i) {
      int a;
      for (int k = a = 0; k < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); k = ++a) {
         sproey ax;
         sprdgy axx;
         if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a), sproey.class)) != null
            && (axx = ax.spr_u2440__u2588_/* $VF was: spr⑀█ */()) != null
            && axx.spr_u203C__u2588_/* $VF was: spr‼█ */() == i) {
            return ax;
         }
      }

      return null;
   }

   public sprwey spr_u258B__u2587_/* $VF was: spr▋▇ */(sprxgy sprxgy, long i) throws Exception {
      sprxgy.spr_u00B6__u2122_/* $VF was: spr¶™ */(this.spr_u2103__u2587_/* $VF was: spr℃▇ */());
      this.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprxgy);
      return this.spr_u215B__u2587_/* $VF was: spr⅛▇ */().spr_u258B__u2587_/* $VF was: spr▋▇ */(sprxgy, i);
   }

   public sprppx spr_u250D__u2588_/* $VF was: spr┍█ */(long i) {
      int a;
      for (int k = a = 0; k < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); k = ++a) {
         if (this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a) instanceof sprzha
            && ((sprzha)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2595__u00A9_/* $VF was: spr▕© */() == i) {
            return (sprppx)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a);
         }
      }

      return null;
   }

   public sprvrx spr_u232B__u2587_/* $VF was: spr⌫▇ */() {
      sprvrx sprvrx = new sprvrx();

      int a;
      for (int j = a = 0; j < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); j = ++a) {
         sprxgy ax;
         if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a), sprxgy.class)) != null) {
            sprvrx.add(ax);
         }
      }

      return sprvrx;
   }

   public sprtay spr_u2511__u2588_/* $VF was: spr┑█ */() {
      int a;
      for (int j = a = this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size() - 1; j >= 0; j = --a) {
         if ((((sprppx)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2583_/* $VF was: spr▃ */() & 65535) == 4085) {
            return (sprtay)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a);
         }
      }

      return null;
   }

   public sprmfy() {
   }

   public sprwey spr_u2593__u2587_/* $VF was: spr▓▇ */(sproey sproey) throws Exception {
      sproey.spr_u00B6__u2122_/* $VF was: spr¶™ */(this.spr_u2103__u2587_/* $VF was: spr℃▇ */());
      this.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sproey);
      return this.spr_u215B__u2587_/* $VF was: spr⅛▇ */().spr_u2512__u2589_/* $VF was: spr┒▉ */(sproey);
   }

   public sprwey spr_u06E9__u2588_/* $VF was: spr۩█ */(sprsxx sprsxx, long i) throws Exception {
      sprsxx.spr_u00B6__u2122_/* $VF was: spr¶™ */(this.spr_u2103__u2587_/* $VF was: spr℃▇ */());
      this.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprsxx);
      return this.spr_u215B__u2587_/* $VF was: spr⅛▇ */().spr_u2531__u2589_/* $VF was: spr┱▉ */(sprsxx, i);
   }

   public int spr_u222E__u2588_/* $VF was: spr∮█ */() throws Exception {
      int i = -1;

      int a;
      for (int k = a = 0; k < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); k = a) {
         if ((((sprppx)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2583_/* $VF was: spr▃ */() & 65535) == 6002) {
            return i;
         }

         if (a == 0) {
            i = 0;
         }

         int l = ((sprppx)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u222B__u2518_/* $VF was: spr∫┘ */();
         a++;
         i += l + 8;
      }

      return i;
   }

   public sprvrx spr_u233E__u2588_/* $VF was: spr⌾█ */() {
      sprvrx sprvrx = new sprvrx();

      int a;
      for (int j = a = 0; j < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); j = ++a) {
         sprsxx ax;
         if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a), sprsxx.class)) != null) {
            sprvrx.add(ax);
         }
      }

      return sprvrx;
   }

   public sprwey spr_u252E__u2587_/* $VF was: spr┮▇ */(sprsxx sprsxx, long i) throws Exception {
      sprsxx.spr_u00B6__u2122_/* $VF was: spr¶™ */(this.spr_u2103__u2587_/* $VF was: spr℃▇ */());
      this.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprsxx);
      return this.spr_u215B__u2587_/* $VF was: spr⅛▇ */().spr_u215C__u2588_/* $VF was: spr⅜█ */(sprsxx, i);
   }

   @Override
   public int[] spr_u233E__u2556_/* $VF was: spr⌾╖ */() {
      return spr_u203C_;
   }

   public sprvrx spr_u2542__u2587_/* $VF was: spr╂▇ */() {
      sprvrx sprvrx = new sprvrx();

      int a;
      for (int j = a = 0; j < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); j = ++a) {
         sprnxx ax;
         if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a), sprnxx.class)) != null) {
            sprvrx.add(ax);
         }
      }

      return sprvrx;
   }

   public long spr_u224B__u2587_/* $VF was: spr≋▇ */(sprnxx sprnxx) {
      sprnxx.spr_u00B6__u2122_/* $VF was: spr¶™ */(this.spr_u2103__u2587_/* $VF was: spr℃▇ */());
      this.spr_u215B__u2584_/* $VF was: spr⅛▄ */(sprnxx);
      return sprnxx.spr_u2595__u00A9_/* $VF was: spr▕© */();
   }

   public sproay spr_u00A7__u2587_/* $VF was: spr§▇ */() throws Exception {
      sproay sproay = null;
      int i = 0;

      int a;
      for (int k = a = 0; k < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); k = ++a) {
         if ((((sprppx)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2583_/* $VF was: spr▃ */() & 65535) == 6002) {
            sprvrx sprvrx = this.spr_u251F__u2556_/* $VF was: spr┟╖ */();
            i++;
            sproay = (sproay)sprvrx.spr_u232C__u00A9_/* $VF was: spr⌬© */(a);
         }
      }

      if (i == 0) {
         throw new sprftaa(sprezh.spr_u2156__u201C_/* $VF was: spr⅖“ */("@hz'hh{ij'^b|tgtzCgukdzh|~Osaj.ukdauj)"));
      } else {
         return sproay;
      }
   }

   public long spr_u2519__u2587_/* $VF was: spr┙▇ */(sproey sproey) {
      sproey.spr_u00B6__u2122_/* $VF was: spr¶™ */(this.spr_u2103__u2587_/* $VF was: spr℃▇ */());
      this.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sproey);
      return sproey.spr_u2595__u00A9_/* $VF was: spr▕© */();
   }

   public long spr_u2030__u2588_/* $VF was: spr‰█ */() {
      long i = 0L;

      int a;
      for (int k = a = 0; k < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); k = ++a) {
         if (this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a) instanceof sprzha) {
            i = Math.max(i, ((sprzha)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2595__u00A9_/* $VF was: spr▕© */());
         }
      }

      return i;
   }

   private long spr_u2103__u2587_() {
      return (long)(this.spr_u2031_++);
   }
}
