package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbrg;
import com.spire.presentation.packages.sprcrg;
import com.spire.presentation.packages.sprczl;
import com.spire.presentation.packages.sprdzg;
import com.spire.presentation.packages.sprebh;
import com.spire.presentation.packages.sprmrg;
import com.spire.presentation.packages.sprqpaa;
import com.spire.presentation.packages.sprrgq;
import com.spire.presentation.packages.sprsci;
import com.spire.presentation.packages.sprsm;
import com.spire.presentation.packages.sprsxg;
import com.spire.presentation.packages.sprtbh;
import com.spire.presentation.packages.sprtm;
import com.spire.presentation.packages.sprtqg;
import com.spire.presentation.packages.sprvyg;
import com.spire.presentation.packages.sprysg;
import com.spire.presentation.packages.spryyg;
import java.io.IOException;
import java.io.OutputStream;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.io.FileOutputStream;
import java.security.Security;

public class sprewg {
   private static final int[] spr_u2026_;
   private static final int[] spr_u203C_;
   private static final int[] spr_u201D_;
   private static final int spr_u2031_ = 10;

   static {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 10;
      aint[1] = 9;
      aint[2] = 8;
      aint[3] = 11;
      spr_u203C_ = aint;
      aint = new int[3];
      flag = true;
      aint[0] = 9;
      aint[1] = 8;
      aint[2] = 7;
      spr_u201D_ = aint;
      aint = new int[4];
      flag = true;
      aint[0] = 2;
      aint[1] = 3;
      aint[2] = 2;
      aint[3] = 0;
      spr_u2026_ = aint;
   }

   public static void main(String[] astring) throws Exception {
      Security.addProvider(new sprsci());
      if (astring.length < 2) {
         System.out.println(sprrgq.spr_u2156__u201C_/* $VF was: spr⅖“ */("i:Z\u0002^0k(R;|,U,I(O&Ii`dZ\u0014\u001b _,U=R=BiK(H:k!I(H,"));
         System.exit(0);
      }

      if (astring[0].equals(sprqpaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("!?"))) {
         if (astring.length < 3) {
            System.out.println(sprrgq.spr_u2156__u201C_/* $VF was: spr⅖“ */("i:Z\u0002^0k(R;|,U,I(O&Ii`dZ\u0014\u001b _,U=R=BiK(H:k!I(H,"));
            System.exit(0);
         }

         FileOutputStream fileoutputstream2 = new FileOutputStream(sprqpaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f;o,i*\"?\u007f="));
         FileOutputStream fileoutputstream3 = new FileOutputStream(sprrgq.spr_u2156__u201C_/* $VF was: spr⅖“ */("9N+\u0015(H*"));
         spr_uFE3B__u232B_/* $VF was: spr︻⌫ */(fileoutputstream2, fileoutputstream3, astring[1], astring[2].toCharArray(), true);
      } else {
         FileOutputStream fileoutputstream = new FileOutputStream(sprqpaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f;o,i*\"<|9"));
         FileOutputStream fileoutputstream1 = new FileOutputStream(sprrgq.spr_u2156__u201C_/* $VF was: spr⅖“ */("9N+\u0015+K."));
         spr_uFE3B__u232B_/* $VF was: spr︻⌫ */(fileoutputstream, fileoutputstream1, astring[0], astring[1].toCharArray(), false);
      }
   }

   private static /* synthetic */ void spr_uFE3B__u232B_(OutputStream arg0, OutputStream arg1, String arg2, char[] arg3, boolean arg4) throws IOException, NoSuchProviderException, sprtqg, NoSuchAlgorithmException {
        Iterator iterator;
        spryyg spryyg2;
        sprsxg sprsxg2;
        sprsxg sprsxg3;
        sprsxg sprsxg4;
        if (arg4) {
            arg0 = new sprczl(arg0);
        }
        sprsm sprsm2 = new sprmrg().spr_u2535__u2013_().spr_u2534_(2);
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "BC");
        sprebh sprebh2 = new sprebh(1, 10).spr_u253B__u2042_("BC");
        sprysg sprysg2 = new sprdzg(9, sprsm2).spr_u253B__u2042_("BC").spr_u2513_(arg3);
        Date date = new Date();
        KeyPairGenerator keyPairGenerator2 = keyPairGenerator;
        keyPairGenerator2.initialize(3072);
        KeyPair keyPair = keyPairGenerator2.generateKeyPair();
        sprvyg sprvyg2 = new sprvyg(1, keyPair, date);
        sprsxg sprsxg5 = sprsxg4 = new sprsxg();
        sprsxg sprsxg6 = sprsxg4;
        sprsxg sprsxg7 = sprsxg4;
        sprsxg7.spr_u2521__u232C_(1 != 0, 1);
        sprsxg7.spr_u322D__u20DF__u232C_(false, spr_u203C_);
        sprsxg6.spr_u2516__u232C_(false, spr_u201D_);
        sprsxg6.spr_u2590__u232B_(false, spr_u2026_);
        sprsxg5.spr_u322F__u20E0__u232B_(false, (byte)1);
        sprsxg5.spr_u2550__u232B_(false, sprvyg2.spr_u2157_());
        keyPairGenerator2.initialize(3072);
        KeyPair keyPair2 = keyPairGenerator2.generateKeyPair();
        sprvyg sprvyg3 = new sprvyg(1, keyPair2, date);
        sprsxg sprsxg8 = sprsxg3 = new sprsxg();
        sprsxg8.spr_u2521__u232C_(true, 2);
        sprsxg8.spr_u2550__u232B_(false, sprvyg2.spr_u2157_());
        keyPairGenerator2.initialize(3072);
        KeyPair keyPair3 = keyPairGenerator2.generateKeyPair();
        sprvyg sprvyg4 = new sprvyg(1, keyPair3, date);
        sprsxg sprsxg9 = sprsxg2 = new sprsxg();
        sprsxg9.spr_u2521__u232C_(true, 12);
        sprsxg9.spr_u2550__u232B_(false, sprvyg2.spr_u2157_());
        spryyg spryyg3 = spryyg2 = new spryyg(19, (sprcrg)sprvyg2, arg2, sprsm2, sprsxg4.spr_u2023_(), null, (sprtm)sprebh2, sprysg2);
        spryyg3.spr_u25A2__u232C_((sprcrg)sprvyg3, sprsxg3.spr_u2023_(), null, (sprtm)sprebh2);
        spryyg3.spr_u222C__u232C_((sprcrg)sprvyg4, sprsxg2.spr_u2023_(), null);
        sprbrg sprbrg2 = spryyg3.spr_u2583__u232B_();
        OutputStream outputStream = arg0;
        sprbrg2.spr_u251C__u2023_(outputStream);
        outputStream.close();
        if (arg4) {
            arg1 = new sprczl(arg1);
        }
        ArrayList arrayList = new ArrayList();
        Iterator iterator2 = iterator = sprbrg2.spr_u2339__u232B_();
        while (iterator2.hasNext()) {
            Iterator iterator3 = iterator;
            iterator2 = iterator3;
            arrayList.add(iterator3.next());
        }
        new sprtbh(arrayList).spr_u251C__u2023_(arg1);
        arg1.close();
    }
}
