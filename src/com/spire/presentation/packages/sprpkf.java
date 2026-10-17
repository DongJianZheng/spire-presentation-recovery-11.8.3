package com.spire.presentation.packages;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class sprpkf implements sprxl {
   private final int spr_u203C_;
   private final String spr_u201D_;
   private static final Map<String, sprpkf> spr_u2031_;

   private sprpkf(int id, String name) {
      this.spr_u203C_ = id;
      this.spr_u201D_ = name;
   }

   @Override
   public String toString() {
      return this.spr_u201D_;
   }

   @Override
   public int spr_u232B__u2013_/* $VF was: spr⌫– */() {
      return this.spr_u203C_;
   }

   public static sprpkf spr_u2589__u222F_/* $VF was: spr▉∯ */(String s, int i, int j, int k, int l, int i1) {
      if (s == null) {
         throw new NullPointerException(sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u0018[\u001bN\u001dH\u001cQ:]\u0019YT\u0001I\u001c\u001aI\u0018P"));
      } else {
         return spr_u2031_.get(spr_u25A9__u222E_/* $VF was: spr▩∮ */(s, i, j, k, l, i1));
      }
   }

   static {
      HashMap hashmap;
      (hashmap = new HashMap())
         .put(
            spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHA-256", 32, 16, 67, 20, 2),
            new sprpkf(1, sprzto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tj\u0002t\u001cs\u000et\u0019fcxc\u0017~\u0015\u000e\u0015d\u0011"))
         );
      hashmap.put(spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHA-256", 32, 16, 67, 20, 4), new sprpkf(2, sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */(",q'o9h+o<}FcF\f[\b+\u000eA\n")));
      hashmap.put(
         spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHA-256", 32, 16, 67, 40, 2),
         new sprpkf(3, sprzto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tj\u0002t\u001cs\u000et\u0019fcxe\u0017~\u0015\u000e\u0015d\u0011"))
      );
      hashmap.put(spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHA-256", 32, 16, 67, 40, 4), new sprpkf(4, sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */(",q'o9h+o<}Fc@\f[\b+\u000eA\n")));
      hashmap.put(
         spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHA-256", 32, 16, 67, 40, 8),
         new sprpkf(5, sprzto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tj\u0002t\u001cs\u000et\u0019fcxe\u0017~\u001f\u000e\u0015d\u0011"))
      );
      hashmap.put(spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHA-256", 32, 16, 67, 60, 3), new sprpkf(6, sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */(",q'o9h+o<}FcB\f[\u000f+\u000eA\n")));
      hashmap.put(
         spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHA-256", 32, 16, 67, 60, 6),
         new sprpkf(7, sprzto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tj\u0002t\u001cs\u000et\u0019fcxg\u0017~\u0011\u000e\u0015d\u0011"))
      );
      hashmap.put(
         spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHA-256", 32, 16, 67, 60, 12),
         new sprpkf(8, sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("d9o'q c't5\u000e+\nD\u0013E\u000e+\u000eA\n"))
      );
      hashmap.put(
         spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHA-512", 64, 16, 131, 20, 2),
         new sprpkf(9, sprzto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tj\u0002t\u001cs\u000et\u0019fcxc\u0017~\u0015\u000e\u0012`\u0015"))
      );
      hashmap.put(spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHA-512", 64, 16, 131, 20, 4), new sprpkf(10, sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */(",q'o9h+o<}FcF\f[\b+\tE\u000e")));
      hashmap.put(
         spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHA-512", 64, 16, 131, 40, 2),
         new sprpkf(11, sprzto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tj\u0002t\u001cs\u000et\u0019fcxe\u0017~\u0015\u000e\u0012`\u0015"))
      );
      hashmap.put(spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHA-512", 64, 16, 131, 40, 4), new sprpkf(12, sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */(",q'o9h+o<}Fc@\f[\b+\tE\u000e")));
      hashmap.put(
         spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHA-512", 64, 16, 131, 40, 8),
         new sprpkf(13, sprzto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tj\u0002t\u001cs\u000et\u0019fcxe\u0017~\u001f\u000e\u0012`\u0015"))
      );
      hashmap.put(
         spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHA-512", 64, 16, 131, 60, 3), new sprpkf(14, sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */(",q'o9h+o<}FcB\f[\u000f+\tE\u000e"))
      );
      hashmap.put(
         spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHA-512", 64, 16, 131, 60, 6),
         new sprpkf(15, sprzto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tj\u0002t\u001cs\u000et\u0019fcxg\u0017~\u0011\u000e\u0012`\u0015"))
      );
      hashmap.put(
         spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHA-512", 64, 16, 131, 60, 12),
         new sprpkf(16, sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("d9o'q c't5\u000e+\nD\u0013E\u000e+\tE\u000e"))
      );
      hashmap.put(
         spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHAKE128", 32, 16, 67, 20, 2),
         new sprpkf(17, sprzto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u001ct\u0002j\u0005x\u0002o\u0010l\u0014xc\u0017~\u0015\u000e\u0015d\u0011"))
      );
      hashmap.put(spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHAKE128", 32, 16, 67, 20, 4), new sprpkf(18, sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("d9o'q c't5w1cF\f[\b+\u000eA\n")));
      hashmap.put(
         spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHAKE128", 32, 16, 67, 40, 2),
         new sprpkf(19, sprzto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u001ct\u0002j\u0005x\u0002o\u0010l\u0014xe\u0017~\u0015\u000e\u0015d\u0011"))
      );
      hashmap.put(spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHAKE128", 32, 16, 67, 40, 4), new sprpkf(20, sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("d9o'q c't5w1c@\f[\b+\u000eA\n")));
      hashmap.put(
         spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHAKE128", 32, 16, 67, 40, 8),
         new sprpkf(21, sprzto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u001ct\u0002j\u0005x\u0002o\u0010l\u0014xe\u0017~\u001f\u000e\u0015d\u0011"))
      );
      hashmap.put(
         spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHAKE128", 32, 16, 67, 60, 3), new sprpkf(22, sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("d9o'q c't5w1cB\f[\u000f+\u000eA\n"))
      );
      hashmap.put(
         spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHAKE128", 32, 16, 67, 60, 6),
         new sprpkf(23, sprzto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u001ct\u0002j\u0005x\u0002o\u0010l\u0014xg\u0017~\u0011\u000e\u0015d\u0011"))
      );
      hashmap.put(
         spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHAKE128", 32, 16, 67, 60, 12),
         new sprpkf(24, sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */(",q'o9h+o<}?y+\nD\u0013E\u000e+\u000eA\n"))
      );
      hashmap.put(
         spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHAKE256", 64, 16, 131, 20, 2),
         new sprpkf(25, sprzto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u001ct\u0002j\u0005x\u0002o\u0010l\u0014xc\u0017~\u0015\u000e\u0012`\u0015"))
      );
      hashmap.put(spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHAKE256", 64, 16, 131, 20, 4), new sprpkf(26, sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("d9o'q c't5w1cF\f[\b+\tE\u000e")));
      hashmap.put(
         spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHAKE256", 64, 16, 131, 40, 2),
         new sprpkf(27, sprzto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u001ct\u0002j\u0005x\u0002o\u0010l\u0014xe\u0017~\u0015\u000e\u0012`\u0015"))
      );
      hashmap.put(spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHAKE256", 64, 16, 131, 40, 4), new sprpkf(28, sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("d9o'q c't5w1c@\f[\b+\tE\u000e")));
      hashmap.put(
         spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHAKE256", 64, 16, 131, 40, 8),
         new sprpkf(29, sprzto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u001ct\u0002j\u0005x\u0002o\u0010l\u0014xe\u0017~\u001f\u000e\u0012`\u0015"))
      );
      hashmap.put(
         spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHAKE256", 64, 16, 131, 60, 3), new sprpkf(30, sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("d9o'q c't5w1cB\f[\u000f+\tE\u000e"))
      );
      hashmap.put(
         spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHAKE256", 64, 16, 131, 60, 6),
         new sprpkf(31, sprzto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u001ct\u0002j\u0005x\u0002o\u0010l\u0014xg\u0017~\u0011\u000e\u0012`\u0015"))
      );
      hashmap.put(
         spr_u25A9__u222E_/* $VF was: spr▩∮ */("SHAKE256", 64, 16, 131, 60, 12),
         new sprpkf(32, sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */(",q'o9h+o<}?y+\nD\u0013E\u000e+\tE\u000e"))
      );
      spr_u2031_ = Collections.unmodifiableMap(hashmap);
   }

   private static String spr_u25A9__u222E_(String arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
      if (arg0 == null) {
         throw new NullPointerException(sprzto.spr_u2156__u201C_("F=@>U8S9J\u001fF<Bq\u001al\u0007?R=K"));
      } else {
         return (new StringBuilder()).insert(0, arg0).append("-").append(arg1).append("-").append(arg2).append("-").append(arg3).append("-").append(arg4).append("-").append(arg5).toString();
      }
   }
}
