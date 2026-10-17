package com.spire.presentation.packages;

public class sprxvs extends sprrys {
   public static final int spr_u201D_ = 11010;

   public sprxvs(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
      this.spr_u25A9__u2543_/* $VF was: spr▩╃ */((short)15);
   }

   public spross[] spr_u2503__u2556_/* $VF was: spr┃╖ */() {
      if (this.spr_u251F__u2556_/* $VF was: spr┟╖ */() == null) {
         return null;
      }

      if (this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size() > 0) {
         spross[] aspross1 = new spross[this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size()];
         boolean flag = true;
         spross[] aspross = aspross1;

         int a;
         for (int j = a = 0; j < aspross.length; j = ++a) {
            if (!(this.spr_u251F__u2556_/* $VF was: spr┟╖ */().get(a) instanceof spryjy)) {
               aspross[a] = (spross)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().get(a);
            } else {
               aspross[a] = null;
            }
         }

         return aspross;
      } else {
         return null;
      }
   }

   public sprxvs() {
      this.spr_u2026_ = 11010;
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(11010);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2554__u21C7_/* $VF was: spr╔⇇ */(15);
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 11010;
   }
}
