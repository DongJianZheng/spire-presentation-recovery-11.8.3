package com.spire.presentation.packages;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public final class sprcup implements sprria {
   private static final sprvrp spr_u00A7_ = sprvrp.spr_u253C__u2536_/* $VF was: spr┼┶ */(sprmah.spr_u2156__u201C_/* $VF was: spr⅖“ */("->6%"));
   private static final sprvrp spr_u2046_ = sprvrp.spr_u253C__u2536_/* $VF was: spr┼┶ */("encoding");
   private static final sprvrp spr_u2122_ = sprvrp.spr_u253C__u2536_/* $VF was: spr┼┶ */(sprabz.spr_u2156__u201C_/* $VF was: spr⅖“ */("@mRoTyP"));
   private static final sprvrp spr_u2021_ = sprvrp.spr_u253C__u2536_/* $VF was: spr┼┶ */("connection");
   private static final sprvrp spr_u2022_ = sprvrp.spr_u253C__u2536_/* $VF was: spr┼┶ */(sprabz.spr_u2156__u201C_/* $VF was: spr⅖“ */("vPxE0Tq\\kP"));
   private static final List<sprvrp> spr_u00AE_;
   private static final List<sprvrp> spr_u00A9_;
   private sprqop spr_u2019_;
   private final spraqp spr_u00B6_;
   private static final List<sprvrp> spr_u201C_;
   private static final sprvrp spr_u2018_ = sprvrp.spr_u253C__u2536_/* $VF was: spr┼┶ */(sprabz.spr_u2156__u201C_/* $VF was: spr⅖“ */("AoTsF{Po\u0018x[~Zy\\sR"));
   private static final sprvrp spr_u2020_ = sprvrp.spr_u253C__u2536_/* $VF was: spr┼┶ */(sprmah.spr_u2156__u201C_/* $VF was: spr⅖“ */("14"));
   private final sprxvp spr_u2026_;
   private sprvqp spr_u203C_;
   private static final List<sprvrp> spr_u201D_;
   private static final sprvrp spr_u2031_ = sprvrp.spr_u253C__u2536_/* $VF was: spr┼┶ */(sprmah.spr_u2156__u201C_/* $VF was: spr⅖“ */("5#*)<|&>+? 218*?"));

   @Override
   public void spr_u2543__u00AE_/* $VF was: spr╃® */() {
      if (this.spr_u2019_ != null) {
         this.spr_u2019_.spr_u224C__u2535_/* $VF was: spr≌┵ */(sprmrp.spr_uFEFF__u2014_);
      }
   }

   public static sprmfq spr_u203B__u2536_/* $VF was: spr※┶ */(List<sprstp> list) throws IOException {
      String s = null;
      String s1 = sprabz.spr_u2156__u201C_/* $VF was: spr⅖“ */("UaIe2\u00043\u0004");
      sprciq sprciq = new sprciq();
      int i = 0;
      int j = list.size();

      for (int i1 = i; i1 < j; i1 = ++i) {
         sprvrp sprvrp = ((sprstp)list.get(i)).spr_u00B6_;
         String s2 = ((sprstp)list.get(i)).spr_u00A9_.spr_u3180__u252B_/* $VF was: sprㆀ┫ */();
         int k;
         i1 = k = 0;

         while (i1 < s2.length()) {
            int l;
            if ((l = s2.indexOf(0, k)) == -1) {
               l = s2.length();
            }

            String s3 = s2.substring(k, l);
            if (sprvrp.equals(sprstp.spr_u2026_)) {
               s = s3;
               i1 = l;
            } else if (sprvrp.equals(sprstp.spr_u2019_)) {
               s1 = s3;
               i1 = l;
            } else {
               if (!spr_u00A9_.contains(sprvrp)) {
                  sprciq.spr_u2533__u2444_/* $VF was: spr┳⑄ */(sprvrp.spr_u3180__u252B_/* $VF was: sprㆀ┫ */(), s3);
               }

               i1 = l;
            }

            i1 = k = i1 + 1;
         }
      }

      if (s == null) {
         throw new ProtocolException(sprmah.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014=! 214!qbk6%$%0\"bq-4$5 #e?*%e!7464+%"));
      }

      sprrnp sprrnp = com.spire.presentation.packages.sprrnp.spr_u251E__u2512_/* $VF was: spr┞┒ */(new StringBuilder().insert(0, s1).append(" ").append(s).toString());
      return new sprmfq()
         .spr_u2525__u2534_/* $VF was: spr┥┴ */(sprdaq.spr_u2026_)
         .spr_u2512__u2535_/* $VF was: spr┒┵ */(sprrnp.spr_u2018_)
         .spr_u2534__u2535_/* $VF was: spr┴┵ */(sprrnp.spr_u2020_)
         .spr_u222F__u2535_/* $VF was: spr∯┵ */(sprciq.spr_u2535__u2013_/* $VF was: spr┵– */());
   }

   public sprcup(spraqp spraqp, sprxvp sprxvp) {
      this.spr_u00B6_ = spraqp;
      this.spr_u2026_ = sprxvp;
   }

   @Override
   public void spr_u322B__u20E1__u00AE_/* $VF was: spr㈫⃡® */(sprecq sprecq) throws IOException {
      if (this.spr_u2019_ == null) {
         this.spr_u203C_.spr_u2588__u2536_/* $VF was: spr█┶ */();
         boolean flag = this.spr_u203C_.spr_u00A7__u2535_/* $VF was: spr§┵ */(sprecq);
         List list = this.spr_u2026_.spr_u3004__u00A9_/* $VF was: spr〄© */() == sprdaq.spr_u203C_ ? spr_u25CD__u2536_/* $VF was: spr◍┶ */(sprecq) : spr_u252B__u2536_/* $VF was: spr┫┶ */(sprecq);
         boolean flag1 = true;
         this.spr_u2019_ = this.spr_u2026_.spr_u2242__u2534_/* $VF was: spr≂┴ */(list, flag, flag1);
         this.spr_u2019_.spr_u251F__u2534_/* $VF was: spr┟┴ */().spr_u2155__u252B_/* $VF was: spr⅕┫ */(this.spr_u203C_.spr_u2021_.spr_u2449__u2502_/* $VF was: spr⑉│ */(), TimeUnit.MILLISECONDS);
         this.spr_u2019_.spr_u2339__u2535_/* $VF was: spr⌹┵ */().spr_u2155__u252B_/* $VF was: spr⅕┫ */(this.spr_u203C_.spr_u2021_.spr_u232E__u2502_/* $VF was: spr⌮│ */(), TimeUnit.MILLISECONDS);
      }
   }

   @Override
   public sprwda spr_u2122__u00AE_/* $VF was: spr™® */(sprecq sprecq, long i) throws IOException {
      return this.spr_u2019_.spr_u2326__u2534_/* $VF was: spr⌦┴ */();
   }

   @Override
   public spreup spr_u2019__u2122_/* $VF was: spr’™ */(sprkaq sprkaq) throws IOException {
      sprwnp sprwnp = new sprwnp(this, this.spr_u2019_.spr_u257A__u2444_/* $VF was: spr╺⑄ */());
      return new sprdpp(sprkaq.spr_u2546__u2533_/* $VF was: spr╆┳ */(), sprvwp.spr_u2021__u2535_/* $VF was: spr‡┵ */(sprwnp));
   }

   public static List<sprstp> spr_u25CD__u2536_/* $VF was: spr◍┶ */(sprecq sprecq) {
      sprycq sprycq = sprecq.spr_u2546__u2533_/* $VF was: spr╆┳ */();
      ArrayList arraylist = new ArrayList(sprycq.spr_u2339_/* $VF was: spr⌹ */() + 4);
      arraylist.add(new sprstp(sprstp.spr_u2031_, sprecq.spr_u2539__u2534_/* $VF was: spr┹┴ */()));
      arraylist.add(new sprstp(sprstp.spr_u201C_, spresp.spr_u2521__u2536_/* $VF was: spr┡┶ */(sprecq.spr_u258C__u2533_/* $VF was: spr▌┳ */())));
      arraylist.add(new sprstp(sprstp.spr_u2018_, sprtpp.spr_u2511__u2535_/* $VF was: spr┑┵ */(sprecq.spr_u258C__u2533_/* $VF was: spr▌┳ */())));
      arraylist.add(new sprstp(sprstp.spr_u2020_, sprecq.spr_u258C__u2533_/* $VF was: spr▌┳ */().spr_u25A9__u2534_/* $VF was: spr▩┴ */()));
      int i = 0;
      int j = sprycq.spr_u2339_/* $VF was: spr⌹ */();

      for (int k = i; k < j; k = ++i) {
         sprvrp sprvrp = com.spire.presentation.packages.sprvrp.spr_u253C__u2536_/* $VF was: spr┼┶ */(sprycq.spr_u2525__u2533_/* $VF was: spr┥┳ */(i).toLowerCase(Locale.US));
         if (!spr_u00AE_.contains(sprvrp)) {
            arraylist.add(new sprstp(sprvrp, sprycq.spr_u21C6__u2533_/* $VF was: spr⇆┳ */(i)));
         }
      }

      return arraylist;
   }

   public static List<sprstp> spr_u252B__u2536_/* $VF was: spr┫┶ */(sprecq sprecq) {
      sprycq sprycq = sprecq.spr_u2546__u2533_/* $VF was: spr╆┳ */();
      ArrayList arraylist = new ArrayList(sprycq.spr_u2339_/* $VF was: spr⌹ */() + 5);
      arraylist.add(new sprstp(sprstp.spr_u2031_, sprecq.spr_u2539__u2534_/* $VF was: spr┹┴ */()));
      arraylist.add(new sprstp(sprstp.spr_u201C_, spresp.spr_u2521__u2536_/* $VF was: spr┡┶ */(sprecq.spr_u258C__u2533_/* $VF was: spr▌┳ */())));
      arraylist.add(new sprstp(sprstp.spr_u2019_, sprabz.spr_u2156__u201C_/* $VF was: spr⅖“ */("UaIe2\u00043\u0004")));
      arraylist.add(new sprstp(sprstp.spr_u201D_, sprtpp.spr_u2511__u2535_/* $VF was: spr┑┵ */(sprecq.spr_u258C__u2533_/* $VF was: spr▌┳ */())));
      arraylist.add(new sprstp(sprstp.spr_u2020_, sprecq.spr_u258C__u2533_/* $VF was: spr▌┳ */().spr_u25A9__u2534_/* $VF was: spr▩┴ */()));
      LinkedHashSet linkedhashset = new LinkedHashSet();
      int i = 0;
      int j = sprycq.spr_u2339_/* $VF was: spr⌹ */();

      for (int i1 = i; i1 < j; i1 = ++i) {
         sprvrp sprvrp = com.spire.presentation.packages.sprvrp.spr_u253C__u2536_/* $VF was: spr┼┶ */(sprycq.spr_u2525__u2533_/* $VF was: spr┥┳ */(i).toLowerCase(Locale.US));
         if (!spr_u201D_.contains(sprvrp)) {
            String s = sprycq.spr_u21C6__u2533_/* $VF was: spr⇆┳ */(i);
            int k;
            if (linkedhashset.add(sprvrp)) {
               arraylist.add(new sprstp(sprvrp, s));
            } else {
               for (int l = k = 0; l < arraylist.size(); l = ++k) {
                  if (((sprstp)arraylist.get(k)).spr_u00B6_.equals(sprvrp)) {
                     String s1 = spr_u232B__u2536_/* $VF was: spr⌫┶ */(((sprstp)arraylist.get(k)).spr_u00A9_.spr_u3180__u252B_/* $VF was: sprㆀ┫ */(), s);
                     arraylist.set(k, new sprstp(sprvrp, s1));
                     break;
                  }
               }
            }
         }
      }

      return arraylist;
   }

   @Override
   public void spr_u233E__u00AE_/* $VF was: spr⌾® */(sprhtp sprhtp) throws IOException {
      sprhtp.spr_u2516__u2536_/* $VF was: spr┖┶ */(this.spr_u2019_.spr_u2326__u2534_/* $VF was: spr⌦┴ */());
   }

   public static sprmfq spr_u2013__u2535_/* $VF was: spr–┵ */(List<sprstp> list) throws IOException {
      String s = null;
      sprciq sprciq = new sprciq();
      int i = 0;
      int j = list.size();

      for (int k = i; k < j; k = ++i) {
         sprvrp sprvrp = ((sprstp)list.get(i)).spr_u00B6_;
         String s1 = ((sprstp)list.get(i)).spr_u00A9_.spr_u3180__u252B_/* $VF was: sprㆀ┫ */();
         if (sprvrp.equals(sprstp.spr_u2026_)) {
            s = s1;
         } else if (!spr_u201C_.contains(sprvrp)) {
            sprciq.spr_u2533__u2444_/* $VF was: spr┳⑄ */(sprvrp.spr_u3180__u252B_/* $VF was: sprㆀ┫ */(), s1);
         }
      }

      if (s == null) {
         throw new ProtocolException(sprmah.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014=! 214!qbk6%$%0\"bq-4$5 #e?*%e!7464+%"));
      }

      sprrnp sprrnp = com.spire.presentation.packages.sprrnp.spr_u251E__u2512_/* $VF was: spr┞┒ */(
         new StringBuilder().insert(0, sprabz.spr_u2156__u201C_/* $VF was: spr⅖“ */("}IaM\u001a,\u001b,\u0015")).append(s).toString()
      );
      return new sprmfq()
         .spr_u2525__u2534_/* $VF was: spr┥┴ */(sprdaq.spr_u203C_)
         .spr_u2512__u2535_/* $VF was: spr┒┵ */(sprrnp.spr_u2018_)
         .spr_u2534__u2535_/* $VF was: spr┴┵ */(sprrnp.spr_u2020_)
         .spr_u222F__u2535_/* $VF was: spr∯┵ */(sprciq.spr_u2535__u2013_/* $VF was: spr┵– */());
   }

   @Override
   public void spr_u2532__u00AE_/* $VF was: spr┲® */() throws IOException {
      this.spr_u2019_.spr_u2326__u2534_/* $VF was: spr⌦┴ */().close();
   }

   @Override
   public void spr_u2535__u00AE_/* $VF was: spr┵® */(sprvqp sprvqp) {
      this.spr_u203C_ = sprvqp;
   }

   @Override
   public sprmfq spr_u2519__u00AE_/* $VF was: spr┙® */() throws IOException {
      return this.spr_u2026_.spr_u3004__u00A9_/* $VF was: spr〄© */() == sprdaq.spr_u203C_
         ? spr_u2013__u2535_/* $VF was: spr–┵ */(this.spr_u2019_.spr_u251B__u2534_/* $VF was: spr┛┴ */())
         : spr_u203B__u2536_/* $VF was: spr※┶ */(this.spr_u2019_.spr_u251B__u2534_/* $VF was: spr┛┴ */());
   }

   static {
      sprvrp[] asprvrp = new sprvrp[11];
      boolean flag = true;
      asprvrp[0] = spr_u2021_;
      asprvrp[1] = spr_u00A7_;
      asprvrp[2] = spr_u2022_;
      asprvrp[3] = spr_u2031_;
      asprvrp[4] = spr_u2018_;
      asprvrp[5] = sprstp.spr_u2031_;
      asprvrp[6] = sprstp.spr_u201C_;
      asprvrp[7] = sprstp.spr_u2020_;
      asprvrp[8] = sprstp.spr_u2018_;
      asprvrp[9] = sprstp.spr_u201D_;
      asprvrp[10] = sprstp.spr_u2019_;
      spr_u201D_ = sprtpp.spr_u250A__u2535_/* $VF was: spr┊┵ */(asprvrp);
      asprvrp = new sprvrp[5];
      flag = true;
      asprvrp[0] = spr_u2021_;
      asprvrp[1] = spr_u00A7_;
      asprvrp[2] = spr_u2022_;
      asprvrp[3] = spr_u2031_;
      asprvrp[4] = spr_u2018_;
      spr_u00A9_ = sprtpp.spr_u250A__u2535_/* $VF was: spr┊┵ */(asprvrp);
      asprvrp = new sprvrp[14];
      flag = true;
      asprvrp[0] = spr_u2021_;
      asprvrp[1] = spr_u00A7_;
      asprvrp[2] = spr_u2022_;
      asprvrp[3] = spr_u2031_;
      asprvrp[4] = spr_u2020_;
      asprvrp[5] = spr_u2018_;
      asprvrp[6] = spr_u2046_;
      asprvrp[7] = spr_u2122_;
      asprvrp[8] = sprstp.spr_u2031_;
      asprvrp[9] = sprstp.spr_u201C_;
      asprvrp[10] = sprstp.spr_u2020_;
      asprvrp[11] = sprstp.spr_u2018_;
      asprvrp[12] = sprstp.spr_u201D_;
      asprvrp[13] = sprstp.spr_u2019_;
      spr_u00AE_ = sprtpp.spr_u250A__u2535_/* $VF was: spr┊┵ */(asprvrp);
      asprvrp = new sprvrp[8];
      flag = true;
      asprvrp[0] = spr_u2021_;
      asprvrp[1] = spr_u00A7_;
      asprvrp[2] = spr_u2022_;
      asprvrp[3] = spr_u2031_;
      asprvrp[4] = spr_u2020_;
      asprvrp[5] = spr_u2018_;
      asprvrp[6] = spr_u2046_;
      asprvrp[7] = spr_u2122_;
      spr_u201C_ = sprtpp.spr_u250A__u2535_/* $VF was: spr┊┵ */(asprvrp);
   }

   public static com.spire.presentation.packages.spraqp spr_u2157__u252B_(com.spire.presentation.packages.sprcup arg0) {
      com.spire.presentation.packages.spraqp recoveredValue0 = arg0.spr_u00B6_;
      return recoveredValue0;
   }

   private static java.lang.String spr_u232B__u2536_(java.lang.String arg0, java.lang.String arg1) {
      java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder((java.lang.String)(arg0));
      java.lang.StringBuilder recoveredValue2 = ((java.lang.StringBuilder)(recoveredValue1)).append((char)((char)0));
      java.lang.StringBuilder recoveredValue3 = ((java.lang.StringBuilder)(recoveredValue2)).append((java.lang.String)(arg1));
      java.lang.String recoveredValue4 = ((java.lang.StringBuilder)(recoveredValue3)).toString();
      return (java.lang.String)(recoveredValue4);
   }
}
