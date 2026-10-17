package com.spire.presentation.packages;

@sprtea
public class sprzhy implements sprjha {
   private long spr_u203C_;
   private sprvfy spr_u201D_ = new sprvfy();
   private int spr_u2031_;

   public void spr_u25A5__u2585_/* $VF was: spr▥▅ */(long i) {
      this.spr_u203C_ = i;
   }

   public void spr_u3004__u2515_/* $VF was: spr〄┕ */(int i) {
      this.spr_u2031_ = i;
      if ((this.spr_u2031_ & 65535) > 4) {
         this.spr_u2031_ = 4;
      }
   }

   public int spr_u2523__u2523_/* $VF was: spr┣┣ */() {
      return this.spr_u2031_;
   }

   public long spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u25A5__u2585_/* $VF was: spr▥▅ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
      this.spr_u2031_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
      this.spr_u201D_ = new sprvfy();
      this.spr_u201D_.spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo);
   }

   @sprtea
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      if (this.spr_u201D_.spr_u2517__u2586_/* $VF was: spr┗▆ */()) {
         throw new Exception(
            sprgpk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001f6'*/d;!:-)(!>- h )0)eieB\u0010-<<\u0014\u000e\u00010'-4<-'*h3!0 -&d\u001c!00\u0018\u0002\u001a1&d+%&c<d %>!h\b-\"<\t)6/-&hh\r& -*<hh\u0000-\")1$0\u001c%*\u0017!>-d'6h\u0010)&\u001b0'4;eie"
            )
         );
      }

      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2593__u00AC_/* $VF was: spr▓¬ */());
      sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u2031_);
      this.spr_u201D_.spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja);
   }

   @sprtea
   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return 6 + this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */();
   }

   public void spr_u2582__u2586_/* $VF was: spr▂▆ */(sprvfy sprvfy) {
      this.spr_u201D_ = sprvfy;
   }

   @sprtea
   public boolean spr_u224C__u2586_/* $VF was: spr≌▆ */(sprzhy sprzhy) {
      return this.spr_u2031_ == sprzhy.spr_u2031_ && this.spr_u201D_.spr_u2541__u2586_/* $VF was: spr╁▆ */(sprzhy.spr_u201D_);
   }

   public sprvfy spr_u25A8__u2586_/* $VF was: spr▨▆ */() {
      return this.spr_u201D_;
   }
}
