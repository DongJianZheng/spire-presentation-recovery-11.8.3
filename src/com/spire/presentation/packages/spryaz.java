package com.spire.presentation.packages;

public class spryaz extends sprrys {
   private static int[] spr_u203C_;
   public static final int spr_u201D_ = 1000;

   public sprydz spr_u25D1__u2588_/* $VF was: spr◑█ */() {
      return (sprydz)this.spr_u232D__u2556_/* $VF was: spr⌭╖ */(1033);
   }

   public sprgxy spr_u2585__u258F_/* $VF was: spr▅▏ */() {
      return (sprgxy)this.spr_u232D__u2556_/* $VF was: spr⌭╖ */(1010);
   }

   public sprnty spr_u322B__u20E1__u258F_/* $VF was: spr㈫⃡▏ */() throws sprftaa {
      sprtca sprtca = this.spr_u2031_.iterator();

      while (sprtca.hasNext()) {
         sprtwr a;
         if ((a = (sprtwr)sprtca.next()).spr_u2339__u2543_/* $VF was: spr⌹╃ */() == 4080 && a.spr_u2591__u2543_/* $VF was: spr░╃ */() == 1) {
            return (sprnty)a;
         }
      }

      throw new sprftaa(sprnica.spr_u2156__u201C_/* $VF was: spr⅖“ */("0C\u0014L0C\u000eV\u0018PSq\u0011K\u0019G1K\u000eV*K\tJ)G\u0005V]L\u0012V]D\u0012W\u0013FS"));
   }

   public spryaz() {
      this.spr_u2026_ = 1000;
   }

   public sprzbz spr_u244A__u2590_/* $VF was: spr⑊▐ */() {
      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = ++a) {
         if (this.spr_u2031_.get(a) instanceof sprzbz && ((sprzbz)this.spr_u2031_.get(a)).spr_u2591__u2543_/* $VF was: spr░╃ */() == 4) {
            return (sprzbz)this.spr_u2031_.get(a);
         }
      }

      return null;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 1000;
   }

   public void spr_u2587__u2590_/* $VF was: spr▇▐ */(sprtwr sprtwr) {
      this.spr_u2103__u2556_/* $VF was: spr℃╖ */(sprtwr, spr_u203C_);
   }

   public sprwvn spr_u2594__u2588_/* $VF was: spr▔█ */(long i) throws sprftaa {
      sprwvn sprwvn = new sprwvn();
      sprnty sprnty = null;

      int a;
      for (int j1 = a = 0; j1 < 3; j1 = ++a) {
         sprnty sprntyx;
         switch (a) {
            case 0:

               sprntyx = sprnty = this.spr_u322B__u20E1__u258F_/* $VF was: spr㈫⃡▏ */();
               break;
            case 1:
               sprntyx = sprnty = this.spr_u2522__u258F_/* $VF was: spr┢▏ */();
               break;
            case 2:
               sprnty = this.spr_u2042__u2590_/* $VF was: spr⁂▐ */();
            default:
               sprntyx = sprnty;
         }

         int ax;
         if (sprntyx != null) {
            for (j1 = ax = 0; j1 < sprnty.spr_u203C_.size(); j1 = ++ax) {
               sprqjy axx;
               spraky axxx;
               if ((
                        axxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                           (axx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprnty.spr_u203C_.get(ax), sprqjy.class)).spr_u2519__u2590_/* $VF was: spr┙▐ */(spraky.class), spraky.class
                        )
                     )
                     != null
                  && axxx.spr_u2505__u2590_/* $VF was: spr┅▐ */() == (i & 4294967295L)) {
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, axx);
                  int axxxx = axxx.spr_u21AE__u2590_/* $VF was: spr↮▐ */();
                  if (axxxx > 1) {
                     j1 = ax + 1;
                     axxxx--;

                     for (int axxxxx = j1; j1 < sprnty.spr_u203C_.size() && axxxx > 0; j1 = axxxxx) {
                        sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprnty.spr_u203C_.get(axxxxx++));
                        axxxx--;
                     }
                  }

                  return sprwvn;
               }
            }
         }
      }

      return sprwvn;
   }

   static {
      int[] aint = new int[30];
      boolean flag = true;
      aint[0] = 1001;
      aint[1] = Integer.MAX_VALUE;
      aint[2] = 1033;
      aint[3] = Integer.MAX_VALUE;
      aint[4] = 1010;
      aint[5] = Integer.MAX_VALUE;
      aint[6] = 2020;
      aint[7] = Integer.MAX_VALUE;
      aint[8] = 1035;
      aint[9] = Integer.MAX_VALUE;
      aint[10] = 4080;
      aint[11] = 1;
      aint[12] = 2000;
      aint[13] = Integer.MAX_VALUE;
      aint[14] = 4057;
      aint[15] = Integer.MAX_VALUE;
      aint[16] = 4080;
      aint[17] = 0;
      aint[18] = 4080;
      aint[19] = 2;
      aint[20] = 1025;
      aint[21] = Integer.MAX_VALUE;
      aint[22] = 1040;
      aint[23] = Integer.MAX_VALUE;
      aint[24] = 1026;
      aint[25] = Integer.MAX_VALUE;
      aint[26] = 1030;
      aint[27] = Integer.MAX_VALUE;
      aint[28] = 6000;
      aint[29] = Integer.MAX_VALUE;
      spr_u203C_ = aint;
   }

   public sprgfz spr_u253B__u2588_/* $VF was: spr┻█ */() {
      return (sprgfz)this.spr_u232D__u2556_/* $VF was: spr⌭╖ */(1001);
   }

   public sprnty spr_u2042__u2590_/* $VF was: spr⁂▐ */() {
      sprtca sprtca = this.spr_u2031_.iterator();

      while (sprtca.hasNext()) {
         sprtwr a;
         if ((a = (sprtwr)sprtca.next()).spr_u2339__u2543_/* $VF was: spr⌹╃ */() == 4080 && a.spr_u2591__u2543_/* $VF was: spr░╃ */() == 2) {
            return (sprnty)a;
         }
      }

      return null;
   }

   public spryaz(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public spraoy spr_u252D__u258F_/* $VF was: spr┭▏ */() {
      return (spraoy)this.spr_u232D__u2556_/* $VF was: spr⌭╖ */(1035);
   }

   public sprdmy spr_u252C__u2590_/* $VF was: spr┬▐ */() {
      return (sprdmy)this.spr_u232D__u2556_/* $VF was: spr⌭╖ */(1025);
   }

   public sprzbz spr_u258B__u258F_/* $VF was: spr▋▏ */() {
      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = ++a) {
         if (this.spr_u2031_.get(a) instanceof sprzbz && ((sprzbz)this.spr_u2031_.get(a)).spr_u2591__u2543_/* $VF was: spr░╃ */() == 3) {
            return (sprzbz)this.spr_u2031_.get(a);
         }
      }

      return null;
   }

   public sprnty spr_u2522__u258F_/* $VF was: spr┢▏ */() {
      sprtca sprtca = this.spr_u2031_.iterator();

      while (sprtca.hasNext()) {
         sprtwr a;
         if ((a = (sprtwr)sprtca.next()).spr_u2339__u2543_/* $VF was: spr⌹╃ */() == 4080 && a.spr_u2591__u2543_/* $VF was: spr░╃ */() == 0) {
            return (sprnty)a;
         }
      }

      return null;
   }

   public sprfky spr_u2554__u2588_/* $VF was: spr╔█ */() {
      return (sprfky)this.spr_u232D__u2556_/* $VF was: spr⌭╖ */(2020);
   }

   public sprjsy spr_u2532__u2590_/* $VF was: spr┲▐ */() {
      return (sprjsy)this.spr_u232D__u2556_/* $VF was: spr⌭╖ */(2000);
   }
}
