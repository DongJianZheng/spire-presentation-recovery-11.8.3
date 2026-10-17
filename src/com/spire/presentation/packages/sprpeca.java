package com.spire.presentation.packages;

import com.spire.presentation.Comment;
import java.util.Comparator;

public class sprpeca implements Comparator {
   public static sprpeca spr_u2031_ = new sprpeca();

   @Override
   public int compare(Object object, Object object1) {
      Comment comment = (Comment)object;
      Comment comment1 = (Comment)object1;
      if ((comment.spr_u2555__u2509_/* $VF was: spr╕┉ */().getId() & 4294967295L) < (comment1.spr_u2555__u2509_/* $VF was: spr╕┉ */().getId() & 4294967295L)) {
         return -1;
      } else {
         return (comment.spr_u2555__u2509_/* $VF was: spr╕┉ */().getId() & 4294967295L) > (comment1.spr_u2555__u2509_/* $VF was: spr╕┉ */().getId() & 4294967295L)
            ? 1
            : String.valueOf(comment1.spr_u00A7_).compareTo(String.valueOf(comment.spr_u00A7_));
      }
   }
}
