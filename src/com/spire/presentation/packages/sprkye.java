package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class sprkye {
   private static final Map spr_u203C_ = new HashMap();
   private static final Map spr_u201D_ = new HashMap();
   private static List spr_u2031_ = Collections.unmodifiableList(new ArrayList());

   public static List spr_u258B__u222E_/* $VF was: spr▋∮ */(sprhgm sprhgm) {
      return sprhgm == null ? spr_u2031_ : Collections.unmodifiableList(Arrays.asList(sprhgm.spr_u322E__u20DE__u201D_/* $VF was: spr㈮⃞” */()));
   }

   public static void spr_u224B__u222E_/* $VF was: spr≋∮ */(sprtpl sprtpl) throws sprsff {
      if (sprtpl.spr_u2509__u201D_/* $VF was: spr┉” */().spr_u2546__u21AE_/* $VF was: spr╆↮ */() != 3) {
         throw new IllegalArgumentException(
            sprtpa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "8\u0001\t\u0010\u0012\u0002\u0012\u0007\u001a\u0010\u001eD\u0016\u0011\b\u0010[\f\u001a\u0012\u001eD\u001a\n[!\u0003\u0010\u001e\n\u001f\u0001\u001f/\u001e\u001d.\u0017\u001a\u0003\u001eD\u001e\u001c\u000f\u0001\u0015\u0017\u0012\u000b\u0015J"
            )
         );
      } else {
         sprrdm sprrdm;
         if ((sprrdm = sprtpl.spr_u2550__u222D_/* $VF was: spr═∭ */(com.spire.presentation.packages.sprrdm.spr_u00AC_)) == null) {
            throw new sprsff(
               sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0010\u0015!\u0004:\u0016:\u00132\u00046P>\u0005 \u0004s\u00182\u00066P2\u001es5+\u00046\u001e7\u00157;6\t\u0006\u00032\u00176P6\b'\u0015=\u0003:\u001f=^"
               )
            );
         } else if (!sprrdm.spr_u2013__u21C7_/* $VF was: spr–⇇ */()) {
            throw new sprsff(
               sprtpa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "'\u001e\u0016\u000f\r\u001d\r\u0018\u0005\u000f\u0001[\t\u000e\u0017\u000fD\u0013\u0005\r\u0001[\u0005\u0015D>\u001c\u000f\u0001\u0015\u0000\u001e\u00000\u0001\u00021\b\u0005\u001c\u0001[\u0001\u0003\u0010\u001e\n\b\r\u0014\n[\t\u001a\u0016\u0010\u0001\u001fD\u001a\u0017[\u0007\t\r\u000f\r\u0018\u0005\u0017J"
               )
            );
         } else {
            sprnyl sprnyl;
            if (!(sprnyl = com.spire.presentation.packages.sprnyl.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrdm.spr_u251E__u21AE_/* $VF was: spr┞↮ */())).spr_u251C__u2500_/* $VF was: spr├─ */(sprpdm.spr_u201D_)
               || sprnyl.spr_u2339_/* $VF was: spr⌹ */() != 1) {
               throw new sprsff(
                  sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0016\b'\u0015=\u00146\u0014\u0018\u0015*% \u00114\u0015s\u001e<\u0004s\u0003<\u001c6\u001c*P'\u0019>\u0015s\u0003'\u0011>\u0000:\u001e4^"
                  )
               );
            }
         }
      }
   }

   public static Collection spr_u2524__u222D_/* $VF was: spr┤∭ */(sprrpl sprrpl, sprlj sprlj) throws sprsff {
      ArrayList arraylist = new ArrayList();
      sprjpm sprjpm;
      if ((sprjpm = sprrpl.spr_u2532__u201D_/* $VF was: spr┲” */()) != null) {
         sprrvm sprrvm = sprjpm.spr_u2585__u2500_/* $VF was: spr▅─ */(sprdl.spr_u2528_);

         int i;
         for (int l = i = 0; l < sprrvm.spr_u2339_/* $VF was: spr⌹ */(); l = ++i) {
            spridn spridn = ((spruem)sprrvm.spr_u2534_/* $VF was: spr┴ */(i)).spr_u251B__u21C6_/* $VF was: spr┛⇆ */();

            int j;
            for (int k = j = 0; k < spridn.spr_u2339_/* $VF was: spr⌹ */(); k = ++j) {
               try {
                  sprlvm sprlvm = com.spire.presentation.packages.sprlvm.spr_u2531__u201C_/* $VF was: spr┱“ */(spridn.spr_u2026__u222B_/* $VF was: spr…∫ */(j));
                  sprqxe sprqxe;
                  spridf spridf = (sprqxe = new sprqxe(sprlvm)).spr_u222C__u201D_/* $VF was: spr∬” */();
                  sprjj sprjj = sprlj.spr_u2013__u00AC_/* $VF was: spr–¬ */(spridf.spr_u2541__u2013_/* $VF was: spr╁– */());
                  OutputStream outputstream = sprjj.spr_u233C_/* $VF was: spr⌼ */();
                  outputstream.write(sprrpl.spr_u2046_/* $VF was: spr⁆ */());
                  outputstream.close();
                  if (!sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(sprjj.spr_u2525_/* $VF was: spr┥ */(), spridf.spr_u2518__u201D_/* $VF was: spr┘” */())) {
                     throw new sprsff(
                        sprtpa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "-\u0015\u0007\u0014\u0016\t\u0001\u0018\u0010[\u0000\u0012\u0003\u001e\u0017\u000fD\u0012\n[\t\u001e\u0017\b\u0005\u001c\u0001[\r\u0016\u0014\t\r\u0015\u0010"
                        )
                     );
                  }

                  arraylist.add(sprqxe);
               } catch (sprhjg sprhjg) {
                  throw new sprsff(
                     sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "%=\u001b=\u001f$\u001es\u00182\u0003;P2\u001c4\u001f!\u0019'\u0018>P \u00006\u0013:\u0016:\u00157P:\u001es\u0004:\u001d6\u0003'\u0011>\u0000"
                     )
                  );
               } catch (Exception exception) {
                  throw new sprsff(
                     sprtpa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "0\u0012\t\u001e\u0017\u000f\u0005\u0016\u0014[\u0007\u0014\u0011\u0017\u0000[\n\u0014\u0010[\u0006\u001eD\u000b\u0005\t\u0017\u001e\u0000"
                     )
                  );
               }
            }
         }
      }

      return arraylist;
   }

   static {
      spr_u201D_.put(sprdl.spr_u258F__uFEFF__u2014_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(16));
      spr_u201D_.put(sprgt.spr_u2020_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(20));
      spr_u201D_.put(sprwr.spr_u2243_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(28));
      spr_u201D_.put(sprwr.spr_u233B_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(32));
      spr_u201D_.put(sprwr.spr_u00B6_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(48));
      spr_u201D_.put(sprwr.spr_u2013_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
      spr_u201D_.put(spris.spr_u2018_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(16));
      spr_u201D_.put(spris.spr_u2013_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(20));
      spr_u201D_.put(spris.spr_u2022_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(32));
      spr_u201D_.put(sprqo.spr_u00B6_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(32));
      spr_u201D_.put(sprdt.spr_u2031_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(32));
      spr_u201D_.put(sprdt.spr_u201D_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
      spr_u201D_.put(sprrq.spr_u2507_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(32));
      spr_u203C_.put(sprdl.spr_u258F__uFEFF__u2014_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "MD5");
      spr_u203C_.put(sprgt.spr_u2020_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "SHA1");
      spr_u203C_.put(sprwr.spr_u2243_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00008\u0012BaD"));
      spr_u203C_.put(sprwr.spr_u233B_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "SHA256");
      spr_u203C_.put(sprwr.spr_u00B6_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "SHA384");
      spr_u203C_.put(sprwr.spr_u2013_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "SHA512");
      spr_u203C_.put(sprdl.spr_u2538_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "SHA1");
      spr_u203C_.put(sprdl.spr_u246B_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprtpa.spr_u2156__u201C_/* $VF was: spr⅖“ */("(,:VIP"));
      spr_u203C_.put(sprdl.spr_u2522_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "SHA256");
      spr_u203C_.put(sprdl.spr_u2516_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "SHA384");
      spr_u203C_.put(sprdl.spr_u2339_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "SHA512");
      spr_u203C_.put(spris.spr_u2018_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\u001a \u0016=\u0017AaH"));
      spr_u203C_.put(spris.spr_u2013_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "RIPEMD160");
      spr_u203C_.put(spris.spr_u2022_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprtpa.spr_u2156__u201C_/* $VF was: spr⅖“ */("624>)?VNR"));
      spr_u203C_.put(sprqo.spr_u00B6_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014?\u0000$`DbA"));
      spr_u203C_.put(sprdt.spr_u2031_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprtpa.spr_u2156__u201C_/* $VF was: spr⅖“ */("#47/WOUJIITJVVVNR"));
      spr_u203C_.put(sprdt.spr_u201D_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u001c#\u0007CgAb]a@bB~EbB"));
      spr_u203C_.put(sprrq.spr_u2507_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprtpa.spr_u2156__u201C_/* $VF was: spr⅖“ */("76W"));
   }

   public static void spr_u2589__u222D_/* $VF was: spr▉∭ */(sprgem sprgem, sprlem sprlem, boolean i, sprco sprco) throws spriye {
      try {
         sprgem.spr_u21C6__u222C_/* $VF was: spr⇆∬ */(sprlem, (boolean)i, sprco);
      } catch (IOException ioexception) {
         throw new spriye(
            new StringBuilder()
               .insert(0, sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00132\u001e=\u001f'P6\u001e0\u001f7\u0015s\u0015+\u00046\u001e \u0019<\u001eiP"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   public static int spr_u250B__u201D_/* $VF was: spr┋” */(String s) throws sprahf {
      Integer integer;
      if ((integer = (Integer)spr_u201D_.get(s)) != null) {
         return integer;
      } else {
         throw new sprahf(
            sprtpa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0000\u0012\u0003\u001e\u0017\u000fD\u001a\b\u001c\u000b\t\r\u000f\f\u0016D\u0018\u0005\u0015\n\u0014\u0010[\u0006\u001eD\u001d\u000b\u000e\n\u001fJ"
            )
         );
      }
   }
}
