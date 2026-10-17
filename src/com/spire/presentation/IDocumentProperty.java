package com.spire.presentation;

import com.spire.presentation.packages.sprfoha;
import com.spire.presentation.packages.sprgtja;
import java.util.Date;

public interface IDocumentProperty {
   String getPropertyName(int i);

   sprgtja spr_u222C__u2026_/* $VF was: spr∬… */();

   String getCategory();

   void setAuthor(String s);

   Date getLastSavedTime();

   void setTotalEditingTime(long i);

   String getFormat();

   String getManager();

   void setLastSavedTime(Date date);

   String getKeywords();

   String getTemplate();

   sprgtja spr_u322B__u20E1__u2026_/* $VF was: spr㈫⃡… */();

   String getComments();

   void setCategory(String s);

   void setCreatedTime(Date date);

   String getSubject();

   void set(String s, Object object) throws DocumentEditException;

   String getTitle();

   String getContentType();

   String getCompany();

   Object get(String s);

   String getAuthor();

   String getContentStatus();

   Date getLastPrinted();

   void setManager(String s);

   void spr_u2031__u2026_/* $VF was: spr‱… */(sprfoha sprfoha);

   void spr_u2540__u2026_/* $VF was: spr╀… */(sprgtja sprgtja);

   void setCompany(String s);

   void spr_u258E__u2026_/* $VF was: spr▎… */(sprgtja sprgtja);

   boolean remove(String s);

   void setSubject(String s);

   boolean getSharedDoc();

   void setTemplate(String s);

   String getLastSavedBy();

   void setFormat(String s);

   int getCount();

   void spr_u3028__u2026_/* $VF was: spr〨… */(sprgtja sprgtja);

   void setContentStatus(String s);

   void setLastSavedBy(String s);

   void setRevisionNumber(int i);

   void setSharedDoc(boolean flag);

   String getApplication();

   void setHyperlinkBase(String s);

   Date getCreatedTime();

   void setApplication(String s);

   sprgtja spr_u215D__u2026_/* $VF was: spr⅝… */();

   void setContentType(String s);

   long getTotalEditingTime();

   void setComments(String s);

   sprfoha spr_u2155__u00B6_/* $VF was: spr⅕¶ */();

   int getRevisionNumber();

   void setLastPrinted(Date date);

   boolean contains(String s);

   void setKeywords(String s);

   String getHyperlinkBase();

   void setTitle(String s);
}
