package com.spire.presentation.packages;

public class sprtoy extends sprtwr {
   public spragp spr_u2026_;
   public spragp spr_u203C_;
   public static final int spr_u201D_ = 6002;

   public sprtoy(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public int spr_u2527__u2590_/* $VF was: spr┧▐ */(sprwvn sprwvn) throws Exception {
      int a = 0;
      int l = 0;
      this.spr_u2026_.clear();

      for (int ax = 0; l < sprwvn.size(); l = ++ax) {
         if (((sprtwr)sprwvn.get(ax)).spr_u2339__u2543_/* $VF was: spr⌹╃ */() != 6002 && ((sprtwr)sprwvn.get(ax)).spr_u2339__u2543_/* $VF was: spr⌹╃ */() != 4085) {
            this.spr_u2026_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(((sprtwr)sprwvn.get(ax)).spr_u2521__u2543_/* $VF was: spr┡╃ */(), a);
            a += ((sprtwr)sprwvn.get(ax)).spr_u222B__u2518_/* $VF was: spr∫┘ */() + 8;
         }
      }

      spryra spryra = this.spr_u2026_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
      int k = 0;

      for (spryra spryrax = spryra; spryrax.hasNext(); spryrax = spryra) {
         k = (Integer)spryra.spr_u2447_/* $VF was: spr⑇ */();
      }

      return k;
   }

   public sprtoy() {
      super.spr_u2026_ = 6002;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      spryra a;
      for (spryra spryrax = a = this.spr_u2026_.spr_u222D__u00AC_/* $VF was: spr∭¬ */(); spryrax.hasNext(); spryrax = a) {
         sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i, 1048576L | ((Integer)a.spr_u2447_/* $VF was: spr⑇ */()).intValue() & 4294967295L);
         int j = i + 4;
         Object object = a.spr_u2540_/* $VF was: spr╀ */();
         i += 8;
         sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, j, (Integer)object);
      }

      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return this.spr_u2026_.size() * 8;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 6002;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      int k = 0;

      while (k < j) {
         long a;
         int l = (int)((a = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + k)) & 1048575L);
         k += 4;
         int ax = (int)(a >> 20);

         int axx;
         for (int j2 = axx = 0; j2 < ax && k < j; j2 = ++axx) {
            int axxx = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + k);
            if (this.spr_u203C_ == null) {
               this.spr_u203C_ = new spragp();
            }

            int i2 = 0;
            new spragp();
            this.spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(axxx, l);
            if (this.spr_u2026_ == null) {
               this.spr_u2026_ = new spragp();
            }

            spragp spragp = this.spr_u2026_;
            Integer integer = l;
            k += 4;
            l++;
            spragp.spr_u2545__u00AC_/* $VF was: spr╅¬ */(integer, axxx);
         }
      }
   }
}
