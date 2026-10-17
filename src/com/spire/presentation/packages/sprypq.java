package com.spire.presentation.packages;

public class sprypq implements sprjia {
   private sprokq spr_u2026_;
   private sprrkq spr_u203C_;
   private sprjbr spr_u201D_;
   private static final sprusca spr_u2031_;

   @Override
   public com.spire.presentation.packages.sprgga spr_u2157__u00A9_(com.spire.presentation.packages.sprjbr arg0) {
      tryExitrecoveredValue0: {
try {
         ((com.spire.presentation.packages.sprypq)(this)).spr_u201D_ = arg0;
         this.spr_u2523__u2013_();
         this.spr_u2046__u252E_();
         
         break tryExitrecoveredValue0;
      } catch (com.spire.presentation.packages.sprmdja recoveredValue2) {
         com.spire.presentation.packages.sprpbr recoveredValue3 = com.spire.presentation.packages.sprpbr.spr_u2102__u2511_();
         com.spire.presentation.packages.sprpdr recoveredValue4 = ((com.spire.presentation.packages.sprpbr)(recoveredValue3)).spr_u2523__u252C_();
         com.spire.presentation.packages.sprpdr recoveredValue5 = com.spire.presentation.packages.sprpdr.spr_u2020_;
         if (((java.lang.Object)(recoveredValue4)) != ((java.lang.Object)(recoveredValue5))) {
            com.spire.presentation.packages.sprbrq recoveredValue8 = new com.spire.presentation.packages.sprbrq((java.lang.String)(("Font parsing exception")), (java.lang.Exception)(recoveredValue2));
            throw recoveredValue8;
         } else {
            com.spire.presentation.packages.sprrkq recoveredValue9 = ((com.spire.presentation.packages.sprypq)(this)).spr_u203C_;
            return (com.spire.presentation.packages.sprgga)(recoveredValue9);
         }
      } catch (com.spire.presentation.packages.sprmmq recoveredValue10) {
         throw recoveredValue10;
      } catch (java.lang.Exception recoveredValue11) {
         com.spire.presentation.packages.sprbrq recoveredValue14 = new com.spire.presentation.packages.sprbrq((java.lang.String)(("Font parsing exception")), (java.lang.Exception)(recoveredValue11));
         throw recoveredValue14;
      }
      }
      com.spire.presentation.packages.sprrkq recoveredValue15 = ((com.spire.presentation.packages.sprypq)(this)).spr_u203C_;
      return (com.spire.presentation.packages.sprgga)(recoveredValue15);
   }

   @Override
   public sprgga spr_u25A7__u00AE_/* $VF was: spr▧® */(sprjbr sprjbr, sprinq sprinq) {
      try {
         this.spr_u201D_ = sprjbr;
         this.spr_u2523__u2013_/* $VF was: spr┣– */();
         this.spr_u251D__u252C_/* $VF was: spr┝┬ */(sprinq);
      } catch (sprmdja sprmdja) {
         if (sprpbr.spr_u2102__u2511_/* $VF was: sprℂ┑ */().spr_u2523__u252C_/* $VF was: spr┣┬ */() == sprpdr.spr_u2020_) {
            return this.spr_u203C_;
         }

         throw new sprbrq("Font parsing exception", sprmdja);
      } catch (sprmmq sprmmq) {
         throw sprmmq;
      } catch (Exception exception) {
         throw new sprbrq("Font parsing exception", exception);
      }

      return this.spr_u203C_;
   }

   static {
      String[] astring = new String[15];
      boolean flag = true;
      astring[0] = "name";
      astring[1] = "maxp";
      astring[2] = "head";
      astring[3] = "glyf";
      astring[4] = "loca";
      astring[5] = "cmap";
      astring[6] = "hhea";
      astring[7] = "hmtx";
      astring[8] = "post";
      astring[9] = "kern";
      astring[10] = "cff";
      astring[11] = "cvt";
      astring[12] = "fpgm";
      astring[13] = "prep";
      astring[14] = "os/2";
      spr_u2031_ = new sprusca(astring);
   }

   
       private /* synthetic */ void spr_u2523__u2013_() {
           sprypq sprypq2;
           if (this.spr_u201D_ == null) {
               throw new sprgzq("Fail to create Font. font can not be found.");
           }
           if (this.spr_u201D_.spr_u2534__u252D_().length == 1 && this.spr_u201D_.spr_u2534__u252D_()[0].spr_u25CD__u2515_() == null) {
               sprypq sprypq3 = this;
               sprypq2 = sprypq3;
               sprypq3.spr_u2026_ = sprypq3.spr_u201D_.spr_u2534__u252D_()[0];
           } else {
               int a;
               int n = a = this.spr_u201D_.spr_u2534__u252D_().length - 1;
               while (n >= 0) {
                   if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_((String)this.spr_u201D_.spr_u2534__u252D_()[a].spr_u25CD__u2515_(), (String)sprnwq.spr_u2023__u2539_().spr_u2540__u252C_()) || sprraia.spr_u25A5__u21C6__uFEFF__u2014_((String)this.spr_u201D_.spr_u2534__u252D_()[a].spr_u25CD__u2515_(), (String)sprnwq.spr_u2023__u2539_().spr_u2512__u252C_()) || sprraia.spr_u25A5__u21C6__uFEFF__u2014_((String)this.spr_u201D_.spr_u2534__u252D_()[a].spr_u25CD__u2515_(), (String)sprnwq.spr_u2023__u2539_().spr_u253B__u252D_())) {
                       this.spr_u2026_ = this.spr_u201D_.spr_u2534__u252D_()[a];
                   }
                   n = --a;
               }
               sprypq2 = this;
           }
           if (sprypq2.spr_u2026_ == null) {
               throw new sprwjq(sprutr.spr_u2156__u201C_((String)"\u001e\u007f\b|\u00190\u0013\u007f\t0\u0011\u007f\u001ct]v\u0012~\t"));
           }
       }

   private void spr_u251D__u252C_(com.spire.presentation.packages.sprinq arg0) {
      this.spr_u251C__u252C_((com.spire.presentation.packages.sprinq)(arg0));
      return;
   }

   private void spr_u251C__u252C_(com.spire.presentation.packages.sprinq arg0) {
      com.spire.presentation.packages.sprxsq recoveredValue0 = com.spire.presentation.packages.sprxsq.spr_u2510__u252E_();
      com.spire.presentation.packages.sprxsq recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprelq recoveredValue4 = new com.spire.presentation.packages.sprelq((com.spire.presentation.packages.sprokq)((((com.spire.presentation.packages.sprypq)(this)).spr_u2026_)), (com.spire.presentation.packages.sprxsq)(recoveredValue1));
      com.spire.presentation.packages.sprelq recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprokq recoveredValue6 = ((com.spire.presentation.packages.sprypq)(this)).spr_u2026_;
      long recoveredValue7 = ((com.spire.presentation.packages.sprokq)(recoveredValue6)).spr_u257B__u00A7_();
      ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue7));
      com.spire.presentation.packages.sprgpq recoveredValue14 = new com.spire.presentation.packages.sprgpq((long)((((com.spire.presentation.packages.sprinq)(arg0)).spr_u00AC__u2518_())), (int)((((com.spire.presentation.packages.sprinq)(arg0)).spr_u201C__u2514_())), (int)((((com.spire.presentation.packages.sprinq)(arg0)).spr_u201C__u2514_())), (int)((((com.spire.presentation.packages.sprinq)(arg0)).spr_u201C__u2514_())), (int)((((com.spire.presentation.packages.sprinq)(arg0)).spr_u201C__u2514_())));
      ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u2242__u252E_((com.spire.presentation.packages.sprgpq)(recoveredValue14));
      int recoveredValue15 = 0;
      int recoveredValue16 = (int)(recoveredValue15);
      int recoveredValue17 = (int)(0);
      looprecoveredValue18: while (true) {
         com.spire.presentation.packages.sprgpq recoveredValue19 = ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u250A__u252D_();
         int recoveredValue20 = ((com.spire.presentation.packages.sprgpq)(recoveredValue19)).spr_u222C__u252E_();
         int recoveredValue21 = (recoveredValue20 & 65535);
         if (recoveredValue17 >= recoveredValue21) {
            java.lang.String recoveredValue22 = "OS/2";
            java.lang.String recoveredValue23 = "prep";
            java.lang.String recoveredValue24 = "fpgm";
            java.lang.String recoveredValue25 = "cvt";
            java.lang.String recoveredValue26 = "cff";
            java.lang.String recoveredValue27 = "kern";
            java.lang.String recoveredValue28 = "glyf";
            java.lang.String recoveredValue29 = "post";
            java.lang.String recoveredValue30 = "hmtx";
            java.lang.String recoveredValue31 = "hhea";
            java.lang.String recoveredValue32 = "cmap";
            java.lang.String recoveredValue33 = "loca";
            java.lang.String recoveredValue34 = "maxp";
            java.lang.String recoveredValue35 = "name";
            java.lang.String recoveredValue36 = "head";
            com.spire.presentation.packages.sprppq recoveredValue37 = ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_uFE3B__u252E_();
            this.spr_u2326__u252C_((java.lang.String)(recoveredValue36), (com.spire.presentation.packages.sprxjq)(recoveredValue37), (com.spire.presentation.packages.sprinq)(arg0));
            com.spire.presentation.packages.sprjnq recoveredValue38 = ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u3027__u252E_();
            this.spr_u258F__u252C_((java.lang.String)(recoveredValue35), (com.spire.presentation.packages.sprxjq)(recoveredValue38), (com.spire.presentation.packages.sprinq)(arg0), (boolean)(((0 & 1) != 0)));
            com.spire.presentation.packages.sprfkq recoveredValue39 = ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u2593__u252E_();
            this.spr_u2326__u252C_((java.lang.String)(recoveredValue34), (com.spire.presentation.packages.sprxjq)(recoveredValue39), (com.spire.presentation.packages.sprinq)(arg0));
            com.spire.presentation.packages.sprflq recoveredValue40 = ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u2540__u252E_();
            this.spr_u258F__u252C_((java.lang.String)(recoveredValue33), (com.spire.presentation.packages.sprxjq)(recoveredValue40), (com.spire.presentation.packages.sprinq)(arg0), (boolean)(((0 & 1) != 0)));
            com.spire.presentation.packages.sprnkq recoveredValue41 = ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u233A__u252D_();
            this.spr_u258F__u252C_((java.lang.String)(recoveredValue32), (com.spire.presentation.packages.sprxjq)(recoveredValue41), (com.spire.presentation.packages.sprinq)(arg0), (boolean)(((0 & 1) != 0)));
            com.spire.presentation.packages.sprduq recoveredValue42 = ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u2031__u252D_();
            this.spr_u2326__u252C_((java.lang.String)(recoveredValue31), (com.spire.presentation.packages.sprxjq)(recoveredValue42), (com.spire.presentation.packages.sprinq)(arg0));
            com.spire.presentation.packages.sprfnq recoveredValue43 = ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u250C__u252E_();
            this.spr_u2326__u252C_((java.lang.String)(recoveredValue30), (com.spire.presentation.packages.sprxjq)(recoveredValue43), (com.spire.presentation.packages.sprinq)(arg0));
            com.spire.presentation.packages.sprgkq recoveredValue44 = ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u2588__u252E_();
            this.spr_u258F__u252C_((java.lang.String)(recoveredValue29), (com.spire.presentation.packages.sprxjq)(recoveredValue44), (com.spire.presentation.packages.sprinq)(arg0), (boolean)(((0 & 1) != 0)));
            com.spire.presentation.packages.spratq recoveredValue45 = ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u251D__u252D_();
            this.spr_u258F__u252C_((java.lang.String)(recoveredValue28), (com.spire.presentation.packages.sprxjq)(recoveredValue45), (com.spire.presentation.packages.sprinq)(arg0), (boolean)(((0 & 1) != 0)));
            com.spire.presentation.packages.sprwnq recoveredValue46 = ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u2520__u252E_();
            this.spr_u258F__u252C_((java.lang.String)(recoveredValue27), (com.spire.presentation.packages.sprxjq)(recoveredValue46), (com.spire.presentation.packages.sprinq)(arg0), (boolean)(((0 & 1) != 0)));
            com.spire.presentation.packages.sprtrq recoveredValue47 = ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u2501__u252D_();
            this.spr_u258F__u252C_((java.lang.String)(recoveredValue26), (com.spire.presentation.packages.sprxjq)(recoveredValue47), (com.spire.presentation.packages.sprinq)(arg0), (boolean)(((0 & 1) != 0)));
            com.spire.presentation.packages.sprrtq recoveredValue48 = ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u2447__u252D_();
            this.spr_u258F__u252C_((java.lang.String)(recoveredValue25), (com.spire.presentation.packages.sprxjq)(recoveredValue48), (com.spire.presentation.packages.sprinq)(arg0), (boolean)(((0 & 1) != 0)));
            com.spire.presentation.packages.sprkmq recoveredValue49 = ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u2511__u252D_();
            this.spr_u258F__u252C_((java.lang.String)(recoveredValue24), (com.spire.presentation.packages.sprxjq)(recoveredValue49), (com.spire.presentation.packages.sprinq)(arg0), (boolean)(((0 & 1) != 0)));
            com.spire.presentation.packages.sprhsq recoveredValue50 = ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u203B__u252E_();
            this.spr_u258F__u252C_((java.lang.String)(recoveredValue23), (com.spire.presentation.packages.sprxjq)(recoveredValue50), (com.spire.presentation.packages.sprinq)(arg0), (boolean)(((0 & 1) != 0)));
            com.spire.presentation.packages.sprxpq recoveredValue51 = ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u2539__u252E_();
            this.spr_u258F__u252C_((java.lang.String)(recoveredValue22), (com.spire.presentation.packages.sprxjq)(recoveredValue51), (com.spire.presentation.packages.sprinq)(arg0), (boolean)(((0 & 1) != 0)));
            com.spire.presentation.packages.sprrkq recoveredValue54 = new com.spire.presentation.packages.sprrkq((com.spire.presentation.packages.sprjbr)((((com.spire.presentation.packages.sprypq)(this)).spr_u201D_)), (com.spire.presentation.packages.sprxsq)(recoveredValue1));
            ((com.spire.presentation.packages.sprypq)(this)).spr_u203C_ = recoveredValue54;
            com.spire.presentation.packages.sprrkq recoveredValue55 = ((com.spire.presentation.packages.sprypq)(this)).spr_u203C_;
            com.spire.presentation.packages.sprxsq recoveredValue56 = ((com.spire.presentation.packages.sprrkq)(recoveredValue55)).spr_u251D__u252E_();
            com.spire.presentation.packages.sprjnq recoveredValue57 = ((com.spire.presentation.packages.sprxsq)(recoveredValue56)).spr_u3027__u252E_();
            if (recoveredValue57 == null) {
               return;
            } else {
               com.spire.presentation.packages.sprrkq recoveredValue58 = ((com.spire.presentation.packages.sprypq)(this)).spr_u203C_;
               com.spire.presentation.packages.sprrkq recoveredValue59 = ((com.spire.presentation.packages.sprypq)(this)).spr_u203C_;
               com.spire.presentation.packages.sprxsq recoveredValue60 = ((com.spire.presentation.packages.sprrkq)(recoveredValue59)).spr_u251D__u252E_();
               com.spire.presentation.packages.sprjnq recoveredValue61 = ((com.spire.presentation.packages.sprxsq)(recoveredValue60)).spr_u3027__u252E_();
               com.spire.presentation.packages.sprwsq recoveredValue62 = com.spire.presentation.packages.sprwsq.spr_u2031_;
               java.lang.String recoveredValue63 = ((com.spire.presentation.packages.sprjnq)(recoveredValue61)).spr_u2579__u252E_((com.spire.presentation.packages.sprwsq)(recoveredValue62));
               ((com.spire.presentation.packages.sprrkq)(recoveredValue58)).spr_u2553__u250E_((java.lang.String)(recoveredValue63));
               com.spire.presentation.packages.sprrkq recoveredValue64 = ((com.spire.presentation.packages.sprypq)(this)).spr_u203C_;
               com.spire.presentation.packages.sprrkq recoveredValue65 = ((com.spire.presentation.packages.sprypq)(this)).spr_u203C_;
               com.spire.presentation.packages.sprxsq recoveredValue66 = ((com.spire.presentation.packages.sprrkq)(recoveredValue65)).spr_u251D__u252E_();
               com.spire.presentation.packages.sprjnq recoveredValue67 = ((com.spire.presentation.packages.sprxsq)(recoveredValue66)).spr_u3027__u252E_();
               com.spire.presentation.packages.sprwsq recoveredValue68 = com.spire.presentation.packages.sprwsq.spr_u2031_;
               com.spire.presentation.packages.spryyq recoveredValue69 = ((com.spire.presentation.packages.sprjnq)(recoveredValue67)).spr_uFE3B__u252D_((com.spire.presentation.packages.sprwsq)(recoveredValue68));
               ((com.spire.presentation.packages.sprrkq)(recoveredValue64)).spr_u250A__u252E_((com.spire.presentation.packages.spryyq)(recoveredValue69));
               com.spire.presentation.packages.sprrkq recoveredValue70 = ((com.spire.presentation.packages.sprypq)(this)).spr_u203C_;
               com.spire.presentation.packages.sprrkq recoveredValue71 = ((com.spire.presentation.packages.sprypq)(this)).spr_u203C_;
               com.spire.presentation.packages.sprxsq recoveredValue72 = ((com.spire.presentation.packages.sprrkq)(recoveredValue71)).spr_u251D__u252E_();
               com.spire.presentation.packages.sprjnq recoveredValue73 = ((com.spire.presentation.packages.sprxsq)(recoveredValue72)).spr_u3027__u252E_();
               com.spire.presentation.packages.sprwsq recoveredValue74 = com.spire.presentation.packages.sprwsq.spr_u2023_;
               com.spire.presentation.packages.spryyq recoveredValue75 = ((com.spire.presentation.packages.sprjnq)(recoveredValue73)).spr_uFE3B__u252D_((com.spire.presentation.packages.sprwsq)(recoveredValue74));
               ((com.spire.presentation.packages.sprrkq)(recoveredValue70)).spr_u224B__u252E_((com.spire.presentation.packages.spryyq)(recoveredValue75));
               com.spire.presentation.packages.sprrkq recoveredValue76 = ((com.spire.presentation.packages.sprypq)(this)).spr_u203C_;
               com.spire.presentation.packages.sprrkq recoveredValue77 = ((com.spire.presentation.packages.sprypq)(this)).spr_u203C_;
               com.spire.presentation.packages.sprxsq recoveredValue78 = ((com.spire.presentation.packages.sprrkq)(recoveredValue77)).spr_u251D__u252E_();
               com.spire.presentation.packages.sprjnq recoveredValue79 = ((com.spire.presentation.packages.sprxsq)(recoveredValue78)).spr_u3027__u252E_();
               com.spire.presentation.packages.sprwsq recoveredValue80 = com.spire.presentation.packages.sprwsq.spr_uFE3B_;
               java.lang.String recoveredValue81 = ((com.spire.presentation.packages.sprjnq)(recoveredValue79)).spr_u2579__u252E_((com.spire.presentation.packages.sprwsq)(recoveredValue80));
               ((com.spire.presentation.packages.sprrkq)(recoveredValue76)).spr_u2444__u252C_((java.lang.String)(recoveredValue81));
               com.spire.presentation.packages.sprrkq recoveredValue82 = ((com.spire.presentation.packages.sprypq)(this)).spr_u203C_;
               com.spire.presentation.packages.sprrkq recoveredValue83 = ((com.spire.presentation.packages.sprypq)(this)).spr_u203C_;
               com.spire.presentation.packages.sprxsq recoveredValue84 = ((com.spire.presentation.packages.sprrkq)(recoveredValue83)).spr_u251D__u252E_();
               com.spire.presentation.packages.sprjnq recoveredValue85 = ((com.spire.presentation.packages.sprxsq)(recoveredValue84)).spr_u3027__u252E_();
               com.spire.presentation.packages.sprwsq recoveredValue86 = com.spire.presentation.packages.sprwsq.spr_u00AE_;
               java.lang.String recoveredValue87 = ((com.spire.presentation.packages.sprjnq)(recoveredValue85)).spr_u2579__u252E_((com.spire.presentation.packages.sprwsq)(recoveredValue86));
               ((com.spire.presentation.packages.sprrkq)(recoveredValue82)).spr_u2557__u252D_((java.lang.String)(recoveredValue87));
               return;
            }
         } else {
            java.lang.String recoveredValue88 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u21AE__u252D_((int)(4));
            java.lang.String recoveredValue89 = recoveredValue88;
            long recoveredValue90 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u00AC__u2518_();
            long recoveredValue91 = recoveredValue90;
            long recoveredValue92 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u00AC__u2518_();
            long recoveredValue93 = recoveredValue92;
            long recoveredValue94 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u00AC__u2518_();
            long recoveredValue95 = recoveredValue94;
            com.spire.presentation.packages.sprusca recoveredValue96 = com.spire.presentation.packages.sprypq.spr_u2031_;
            java.lang.String recoveredValue97 = ((java.lang.String)(recoveredValue89)).toLowerCase();
            java.lang.String recoveredValue98 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue97));
            int recoveredValue99 = ((com.spire.presentation.packages.sprusca)(recoveredValue96)).spr_u2327__u2157_((java.lang.String)(recoveredValue98));
            switch (recoveredValue99) {
               case 0: {
               com.spire.presentation.packages.sprxsq recoveredValue100 = (com.spire.presentation.packages.sprxsq)(recoveredValue1);
               looprecoveredValue101: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprxsq recoveredValue102 = (com.spire.presentation.packages.sprxsq)(recoveredValue100);
                     recoveredValue100 = recoveredValue102;
                     continue looprecoveredValue101;
                  } else {
                     com.spire.presentation.packages.sprjnq recoveredValue104 = new com.spire.presentation.packages.sprjnq((com.spire.presentation.packages.sprelq)(recoveredValue5), (long)(recoveredValue91), (long)(recoveredValue93), (long)(recoveredValue95));
                     ((com.spire.presentation.packages.sprxsq)(recoveredValue100)).spr_u253A__u252E_((com.spire.presentation.packages.sprjnq)(recoveredValue104));
                     int recoveredValue105 = recoveredValue16 + (1);
                     int recoveredValue106 = (int)(recoveredValue105);
                     int recoveredValue107 = (int)(recoveredValue105);
                     recoveredValue16 = recoveredValue106;
                     recoveredValue17 = recoveredValue107;
                     continue looprecoveredValue18;
                  }
               }
               }
               case 1: {
               com.spire.presentation.packages.sprfkq recoveredValue109 = new com.spire.presentation.packages.sprfkq((com.spire.presentation.packages.sprelq)(recoveredValue5), (long)(recoveredValue91), (long)(recoveredValue93), (long)(recoveredValue95));
               ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u222E__u252D_((com.spire.presentation.packages.sprfkq)(recoveredValue109));
               int recoveredValue110 = recoveredValue16 + (1);
               int recoveredValue111 = (int)(recoveredValue110);
               int recoveredValue112 = (int)(recoveredValue110);
               recoveredValue16 = recoveredValue111;
               recoveredValue17 = recoveredValue112;
               continue looprecoveredValue18;
               }
               case 2: {
               com.spire.presentation.packages.sprppq recoveredValue114 = new com.spire.presentation.packages.sprppq((com.spire.presentation.packages.sprelq)(recoveredValue5), (long)(recoveredValue91), (long)(recoveredValue93), (long)(recoveredValue95));
               ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u2524__u252D_((com.spire.presentation.packages.sprppq)(recoveredValue114));
               int recoveredValue115 = recoveredValue16 + (1);
               int recoveredValue116 = (int)(recoveredValue115);
               int recoveredValue117 = (int)(recoveredValue115);
               recoveredValue16 = recoveredValue116;
               recoveredValue17 = recoveredValue117;
               continue looprecoveredValue18;
               }
               case 3: {
               com.spire.presentation.packages.spratq recoveredValue119 = new com.spire.presentation.packages.spratq((com.spire.presentation.packages.sprelq)(recoveredValue5), (long)(recoveredValue91), (long)(recoveredValue93), (long)(recoveredValue95));
               ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u253D__u252E_((com.spire.presentation.packages.spratq)(recoveredValue119));
               int recoveredValue120 = recoveredValue16 + (1);
               int recoveredValue121 = (int)(recoveredValue120);
               int recoveredValue122 = (int)(recoveredValue120);
               recoveredValue16 = recoveredValue121;
               recoveredValue17 = recoveredValue122;
               continue looprecoveredValue18;
               }
               case 4: {
               com.spire.presentation.packages.sprflq recoveredValue124 = new com.spire.presentation.packages.sprflq((com.spire.presentation.packages.sprelq)(recoveredValue5), (long)(recoveredValue91), (long)(recoveredValue93), (long)(recoveredValue95));
               ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u251F__u252D_((com.spire.presentation.packages.sprflq)(recoveredValue124));
               int recoveredValue125 = recoveredValue16 + (1);
               int recoveredValue126 = (int)(recoveredValue125);
               int recoveredValue127 = (int)(recoveredValue125);
               recoveredValue16 = recoveredValue126;
               recoveredValue17 = recoveredValue127;
               continue looprecoveredValue18;
               }
               case 5: {
               com.spire.presentation.packages.sprnkq recoveredValue129 = new com.spire.presentation.packages.sprnkq((com.spire.presentation.packages.sprelq)(recoveredValue5), (long)(recoveredValue91), (long)(recoveredValue93), (long)(recoveredValue95));
               ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u2440__u252D_((com.spire.presentation.packages.sprnkq)(recoveredValue129));
               int recoveredValue130 = recoveredValue16 + (1);
               int recoveredValue131 = (int)(recoveredValue130);
               int recoveredValue132 = (int)(recoveredValue130);
               recoveredValue16 = recoveredValue131;
               recoveredValue17 = recoveredValue132;
               continue looprecoveredValue18;
               }
               case 6: {
               com.spire.presentation.packages.sprduq recoveredValue134 = new com.spire.presentation.packages.sprduq((com.spire.presentation.packages.sprelq)(recoveredValue5), (long)(recoveredValue91), (long)(recoveredValue93), (long)(recoveredValue95));
               ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u2046__u252D_((com.spire.presentation.packages.sprduq)(recoveredValue134));
               int recoveredValue135 = recoveredValue16 + (1);
               int recoveredValue136 = (int)(recoveredValue135);
               int recoveredValue137 = (int)(recoveredValue135);
               recoveredValue16 = recoveredValue136;
               recoveredValue17 = recoveredValue137;
               continue looprecoveredValue18;
               }
               case 7: {
               com.spire.presentation.packages.sprfnq recoveredValue139 = new com.spire.presentation.packages.sprfnq((com.spire.presentation.packages.sprelq)(recoveredValue5), (long)(recoveredValue91), (long)(recoveredValue93), (long)(recoveredValue95));
               ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u215B__u252E_((com.spire.presentation.packages.sprfnq)(recoveredValue139));
               int recoveredValue140 = recoveredValue16 + (1);
               int recoveredValue141 = (int)(recoveredValue140);
               int recoveredValue142 = (int)(recoveredValue140);
               recoveredValue16 = recoveredValue141;
               recoveredValue17 = recoveredValue142;
               continue looprecoveredValue18;
               }
               case 8: {
               com.spire.presentation.packages.sprgkq recoveredValue144 = new com.spire.presentation.packages.sprgkq((com.spire.presentation.packages.sprelq)(recoveredValue5), (long)(recoveredValue91), (long)(recoveredValue93), (long)(recoveredValue95));
               ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u250D__u252D_((com.spire.presentation.packages.sprgkq)(recoveredValue144));
               int recoveredValue145 = recoveredValue16 + (1);
               int recoveredValue146 = (int)(recoveredValue145);
               int recoveredValue147 = (int)(recoveredValue145);
               recoveredValue16 = recoveredValue146;
               recoveredValue17 = recoveredValue147;
               continue looprecoveredValue18;
               }
               case 9: {
               com.spire.presentation.packages.sprwnq recoveredValue149 = new com.spire.presentation.packages.sprwnq((com.spire.presentation.packages.sprelq)(recoveredValue5), (long)(recoveredValue91), (long)(recoveredValue93), (long)(recoveredValue95));
               ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u2120__u252E_((com.spire.presentation.packages.sprwnq)(recoveredValue149));
               int recoveredValue150 = recoveredValue16 + (1);
               int recoveredValue151 = (int)(recoveredValue150);
               int recoveredValue152 = (int)(recoveredValue150);
               recoveredValue16 = recoveredValue151;
               recoveredValue17 = recoveredValue152;
               continue looprecoveredValue18;
               }
               case 10: {
               com.spire.presentation.packages.sprtrq recoveredValue154 = new com.spire.presentation.packages.sprtrq((com.spire.presentation.packages.sprelq)(recoveredValue5), (long)(recoveredValue91), (long)(recoveredValue93), (long)(recoveredValue95));
               ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u2586__u252E_((com.spire.presentation.packages.sprtrq)(recoveredValue154));
               int recoveredValue155 = recoveredValue16 + (1);
               int recoveredValue156 = (int)(recoveredValue155);
               int recoveredValue157 = (int)(recoveredValue155);
               recoveredValue16 = recoveredValue156;
               recoveredValue17 = recoveredValue157;
               continue looprecoveredValue18;
               }
               case 11: {
               com.spire.presentation.packages.sprrtq recoveredValue159 = new com.spire.presentation.packages.sprrtq((com.spire.presentation.packages.sprelq)(recoveredValue5), (long)(recoveredValue91), (long)(recoveredValue93), (long)(recoveredValue95));
               ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u2327__u252D_((com.spire.presentation.packages.sprrtq)(recoveredValue159));
               int recoveredValue160 = recoveredValue16 + (1);
               int recoveredValue161 = (int)(recoveredValue160);
               int recoveredValue162 = (int)(recoveredValue160);
               recoveredValue16 = recoveredValue161;
               recoveredValue17 = recoveredValue162;
               continue looprecoveredValue18;
               }
               case 12: {
               com.spire.presentation.packages.sprkmq recoveredValue164 = new com.spire.presentation.packages.sprkmq((com.spire.presentation.packages.sprelq)(recoveredValue5), (long)(recoveredValue91), (long)(recoveredValue93), (long)(recoveredValue95));
               ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u2102__u252E_((com.spire.presentation.packages.sprkmq)(recoveredValue164));
               int recoveredValue165 = recoveredValue16 + (1);
               int recoveredValue166 = (int)(recoveredValue165);
               int recoveredValue167 = (int)(recoveredValue165);
               recoveredValue16 = recoveredValue166;
               recoveredValue17 = recoveredValue167;
               continue looprecoveredValue18;
               }
               case 13: {
               com.spire.presentation.packages.sprhsq recoveredValue169 = new com.spire.presentation.packages.sprhsq((com.spire.presentation.packages.sprelq)(recoveredValue5), (long)(recoveredValue91), (long)(recoveredValue93), (long)(recoveredValue95));
               ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u250F__u252E_((com.spire.presentation.packages.sprhsq)(recoveredValue169));
               int recoveredValue170 = recoveredValue16 + (1);
               int recoveredValue171 = (int)(recoveredValue170);
               int recoveredValue172 = (int)(recoveredValue170);
               recoveredValue16 = recoveredValue171;
               recoveredValue17 = recoveredValue172;
               continue looprecoveredValue18;
               }
               case 14: {
               com.spire.presentation.packages.sprxpq recoveredValue174 = new com.spire.presentation.packages.sprxpq((com.spire.presentation.packages.sprelq)(recoveredValue5), (long)(recoveredValue91), (long)(recoveredValue93), (long)(recoveredValue95));
               ((com.spire.presentation.packages.sprxsq)(recoveredValue1)).spr_u2556__u252E_((com.spire.presentation.packages.sprxpq)(recoveredValue174));
               int recoveredValue175 = recoveredValue16 + (1);
               int recoveredValue176 = (int)(recoveredValue175);
               int recoveredValue177 = (int)(recoveredValue175);
               recoveredValue16 = recoveredValue176;
               recoveredValue17 = recoveredValue177;
               continue looprecoveredValue18;
               }
               default: {
               int recoveredValue178 = recoveredValue16 + (1);
               int recoveredValue179 = (int)(recoveredValue178);
               int recoveredValue180 = (int)(recoveredValue178);
               recoveredValue16 = recoveredValue179;
               recoveredValue17 = recoveredValue180;
               continue looprecoveredValue18;
               }
            }
         }
      }
   }

   private void spr_u2326__u252C_(java.lang.String arg0, com.spire.presentation.packages.sprxjq arg1, com.spire.presentation.packages.sprinq arg2) {
      this.spr_u258F__u252C_((java.lang.String)(arg0), (com.spire.presentation.packages.sprxjq)(arg1), (com.spire.presentation.packages.sprinq)(arg2), (boolean)(((1 & 1) != 0)));
      return;
   }

   private void spr_u258F__u252C_(java.lang.String arg0, com.spire.presentation.packages.sprxjq arg1, com.spire.presentation.packages.sprinq arg2, boolean arg3) {
      if (arg1 == null) {
         if (!((arg3 ? 1 : 0) == 0)) {
            if (!(arg1 != null)) {
               java.lang.String recoveredValue1;
               java.lang.Object[] recoveredValue2;
               java.lang.String recoveredValue3;
               com.spire.presentation.packages.sprbrq recoveredValue4 = new com.spire.presentation.packages.sprbrq((switch (0) { default -> {
                  recoveredValue1 = "The required table '{0}' was not found.";
                  recoveredValue2 = new java.lang.Object[1];
                  ((java.lang.Object[])(recoveredValue2))[0] = arg0;
                  recoveredValue3 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue1), (java.lang.Object[])(recoveredValue2));
                  yield (java.lang.String)(recoveredValue3);
               } }));
               throw recoveredValue4;
            }
            java.lang.String recoveredValue6;
            java.lang.Object[] recoveredValue7;
            java.lang.String recoveredValue8;
            com.spire.presentation.packages.sprbrq recoveredValue9 = new com.spire.presentation.packages.sprbrq((switch (0) { default -> {
               recoveredValue6 = "The required table '{0}' is out of file. The font file is broken.";
               recoveredValue7 = new java.lang.Object[1];
               ((java.lang.Object[])(recoveredValue7))[0] = arg0;
               recoveredValue8 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue6), (java.lang.Object[])(recoveredValue7));
               yield (java.lang.String)(recoveredValue8);
            } }));
            throw recoveredValue9;
         }
         return;
      } else {
         long recoveredValue10 = ((com.spire.presentation.packages.sprxjq)(arg1)).spr_u257B__u00A7_();
         long recoveredValue11 = (recoveredValue10 & 4294967295L);
         long recoveredValue12 = ((com.spire.presentation.packages.sprinq)(arg2)).spr_u2554__u250C_();
         int recoveredValue13 = (recoveredValue11 > recoveredValue12 ? 1 : recoveredValue11 == recoveredValue12 ? 0 : -1);
         if (!(recoveredValue13 >= 0)) {
            try {
               long recoveredValue14 = ((com.spire.presentation.packages.sprinq)(arg2)).spr_u25A6_();
               long recoveredValue15 = recoveredValue14;
               ((com.spire.presentation.packages.sprxjq)(arg1)).spr_u2547__u252E_((com.spire.presentation.packages.sprinq)(arg2));
               ((com.spire.presentation.packages.sprinq)(arg2)).spr_u233C__u252D_((long)(recoveredValue15));
               return;
            } catch (com.spire.presentation.packages.sprmdja recoveredValue16) {
               com.spire.presentation.packages.sprpbr recoveredValue17 = com.spire.presentation.packages.sprpbr.spr_u2102__u2511_();
               com.spire.presentation.packages.sprpdr recoveredValue18 = ((com.spire.presentation.packages.sprpbr)(recoveredValue17)).spr_u2523__u252C_();
               com.spire.presentation.packages.sprpdr recoveredValue19 = com.spire.presentation.packages.sprpdr.spr_u2020_;
               if (!(((java.lang.Object)(recoveredValue18)) != ((java.lang.Object)(recoveredValue19)))) {
                  return;
               }
               com.spire.presentation.packages.sprbrq recoveredValue22 = new com.spire.presentation.packages.sprbrq((java.lang.String)(("Font parsing exception")), (java.lang.Exception)(recoveredValue16));
               throw recoveredValue22;
            } catch (java.lang.Exception recoveredValue23) {
               java.lang.String recoveredValue25;
               java.lang.Object[] recoveredValue26;
               java.lang.String recoveredValue27;
               com.spire.presentation.packages.sprbrq recoveredValue28 = new com.spire.presentation.packages.sprbrq((switch (0) { default -> {
                  recoveredValue25 = "Parsing of table '{0}' has failed.";
                  recoveredValue26 = new java.lang.Object[1];
                  ((java.lang.Object[])(recoveredValue26))[0] = arg0;
                  recoveredValue27 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue25), (java.lang.Object[])(recoveredValue26));
                  yield (java.lang.String)(recoveredValue27);
               } }), (java.lang.Exception)(recoveredValue23));
               throw recoveredValue28;
            }
         }
         if (!((arg3 ? 1 : 0) == 0)) {
            if (!(arg1 != null)) {
               java.lang.String recoveredValue30;
               java.lang.Object[] recoveredValue31;
               java.lang.String recoveredValue32;
               com.spire.presentation.packages.sprbrq recoveredValue33 = new com.spire.presentation.packages.sprbrq((switch (0) { default -> {
                  recoveredValue30 = "The required table '{0}' was not found.";
                  recoveredValue31 = new java.lang.Object[1];
                  ((java.lang.Object[])(recoveredValue31))[0] = arg0;
                  recoveredValue32 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue30), (java.lang.Object[])(recoveredValue31));
                  yield (java.lang.String)(recoveredValue32);
               } }));
               throw recoveredValue33;
            }
            java.lang.String recoveredValue35;
            java.lang.Object[] recoveredValue36;
            java.lang.String recoveredValue37;
            com.spire.presentation.packages.sprbrq recoveredValue38 = new com.spire.presentation.packages.sprbrq((switch (0) { default -> {
               recoveredValue35 = "The required table '{0}' is out of file. The font file is broken.";
               recoveredValue36 = new java.lang.Object[1];
               ((java.lang.Object[])(recoveredValue36))[0] = arg0;
               recoveredValue37 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue35), (java.lang.Object[])(recoveredValue36));
               yield (java.lang.String)(recoveredValue37);
            } }));
            throw recoveredValue38;
         }
         return;
      }
   }

   private void spr_u2046__u252E_() {
      com.spire.presentation.packages.sprinq recoveredValue3 = new com.spire.presentation.packages.sprinq((com.spire.presentation.packages.sprrbr)((((com.spire.presentation.packages.sprokq)((((com.spire.presentation.packages.sprypq)(this)).spr_u2026_))).spr_u2514__u252D_())));
      com.spire.presentation.packages.sprinq recoveredValue4 = recoveredValue3;
      tryExitrecoveredValue5: {
try {
         this.spr_u251C__u252C_((com.spire.presentation.packages.sprinq)(recoveredValue4));
         
         break tryExitrecoveredValue5;
      } catch (java.lang.Throwable recoveredValue7) {
         if (recoveredValue4 == null) {
            throw recoveredValue7;
         } else {
            ((com.spire.presentation.packages.sprinq)(recoveredValue4)).spr_u215D__u2122_();
            throw recoveredValue7;
         }
      }
      }
      if (!(recoveredValue4 == null)) {
         ((com.spire.presentation.packages.sprinq)(recoveredValue4)).spr_u215D__u2122_();
         return;
      }
      return;
   }
}
