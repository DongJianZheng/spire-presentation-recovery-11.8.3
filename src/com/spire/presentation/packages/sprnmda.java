package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class sprnmda extends sprkxca {
   public static HashMap<Integer, Integer> spr_u201D_ = new HashMap<>();
   public static HashMap<Integer, Integer> spr_u2031_ = new HashMap<>();

   @Override
   public byte spr_u2444__u215C_/* $VF was: spr⑄⅜ */(char i) {
      if (spr_u2031_.containsKey(i)) {
         return spr_u2031_.get(i).byteValue();
      }

      short short6;
      switch (i) {
         case 8216:
            short6 = 157;


            int short5 = 157;
            break;
         case 8217:
            short short4;
            short6 = short4 = 158;
            break;
         case 8218:
         case 8219:
         case 8222:
         case 8223:
         case 8224:
         case 8225:
         default:
            byte b0;
            short6 = b0 = 63;
            break;
         case 8220:
            short short3;
            short6 = short3 = 141;
            break;
         case 8221:
            short short2;
            short6 = short2 = 142;
            break;
         case 8226:
            short short1;
            short6 = short1 = 145;
      }

      return (byte)short6;
   }

   public sprnmda() {
      super(10021);
   }

   static {
      spr_u201D_.put(0, 0);
      spr_u201D_.put(1, 1);
      spr_u201D_.put(2, 2);
      spr_u201D_.put(3, 3);
      spr_u201D_.put(4, 4);
      spr_u201D_.put(5, 5);
      spr_u201D_.put(6, 6);
      spr_u201D_.put(7, 7);
      spr_u201D_.put(8, 8);
      spr_u201D_.put(9, 9);
      spr_u201D_.put(10, 10);
      spr_u201D_.put(11, 11);
      spr_u201D_.put(12, 12);
      spr_u201D_.put(13, 13);
      spr_u201D_.put(14, 14);
      spr_u201D_.put(15, 15);
      spr_u201D_.put(16, 16);
      spr_u201D_.put(17, 17);
      spr_u201D_.put(18, 18);
      spr_u201D_.put(19, 19);
      spr_u201D_.put(20, 20);
      spr_u201D_.put(21, 21);
      spr_u201D_.put(22, 22);
      spr_u201D_.put(23, 23);
      spr_u201D_.put(24, 24);
      spr_u201D_.put(25, 25);
      spr_u201D_.put(26, 26);
      spr_u201D_.put(27, 27);
      spr_u201D_.put(28, 28);
      spr_u201D_.put(29, 29);
      spr_u201D_.put(30, 30);
      spr_u201D_.put(31, 31);
      spr_u201D_.put(32, 32);
      spr_u201D_.put(33, 33);
      spr_u201D_.put(34, 34);
      spr_u201D_.put(35, 35);
      spr_u201D_.put(36, 36);
      spr_u201D_.put(37, 37);
      spr_u201D_.put(38, 38);
      spr_u201D_.put(39, 39);
      spr_u201D_.put(40, 40);
      spr_u201D_.put(41, 41);
      spr_u201D_.put(42, 42);
      spr_u201D_.put(43, 43);
      spr_u201D_.put(44, 44);
      spr_u201D_.put(45, 45);
      spr_u201D_.put(46, 46);
      spr_u201D_.put(47, 47);
      spr_u201D_.put(48, 48);
      spr_u201D_.put(49, 49);
      spr_u201D_.put(50, 50);
      spr_u201D_.put(51, 51);
      spr_u201D_.put(52, 52);
      spr_u201D_.put(53, 53);
      spr_u201D_.put(54, 54);
      spr_u201D_.put(55, 55);
      spr_u201D_.put(56, 56);
      spr_u201D_.put(57, 57);
      spr_u201D_.put(58, 58);
      spr_u201D_.put(59, 59);
      spr_u201D_.put(60, 60);
      spr_u201D_.put(61, 61);
      spr_u201D_.put(62, 62);
      spr_u201D_.put(63, 63);
      spr_u201D_.put(64, 64);
      spr_u201D_.put(65, 65);
      spr_u201D_.put(66, 66);
      spr_u201D_.put(67, 67);
      spr_u201D_.put(68, 68);
      spr_u201D_.put(69, 69);
      spr_u201D_.put(70, 70);
      spr_u201D_.put(71, 71);
      spr_u201D_.put(72, 72);
      spr_u201D_.put(73, 73);
      spr_u201D_.put(74, 74);
      spr_u201D_.put(75, 75);
      spr_u201D_.put(76, 76);
      spr_u201D_.put(77, 77);
      spr_u201D_.put(78, 78);
      spr_u201D_.put(79, 79);
      spr_u201D_.put(80, 80);
      spr_u201D_.put(81, 81);
      spr_u201D_.put(82, 82);
      spr_u201D_.put(83, 83);
      spr_u201D_.put(84, 84);
      spr_u201D_.put(85, 85);
      spr_u201D_.put(86, 86);
      spr_u201D_.put(87, 87);
      spr_u201D_.put(88, 88);
      spr_u201D_.put(89, 89);
      spr_u201D_.put(90, 90);
      spr_u201D_.put(91, 91);
      spr_u201D_.put(92, 92);
      spr_u201D_.put(93, 93);
      spr_u201D_.put(94, 94);
      spr_u201D_.put(95, 95);
      spr_u201D_.put(96, 96);
      spr_u201D_.put(97, 97);
      spr_u201D_.put(98, 98);
      spr_u201D_.put(99, 99);
      spr_u201D_.put(100, 100);
      spr_u201D_.put(101, 101);
      spr_u201D_.put(102, 102);
      spr_u201D_.put(103, 103);
      spr_u201D_.put(104, 104);
      spr_u201D_.put(105, 105);
      spr_u201D_.put(106, 106);
      spr_u201D_.put(107, 107);
      spr_u201D_.put(108, 108);
      spr_u201D_.put(109, 109);
      spr_u201D_.put(110, 110);
      spr_u201D_.put(111, 111);
      spr_u201D_.put(112, 112);
      spr_u201D_.put(113, 113);
      spr_u201D_.put(114, 114);
      spr_u201D_.put(115, 115);
      spr_u201D_.put(116, 116);
      spr_u201D_.put(117, 117);
      spr_u201D_.put(118, 118);
      spr_u201D_.put(119, 119);
      spr_u201D_.put(120, 120);
      spr_u201D_.put(121, 121);
      spr_u201D_.put(122, 122);
      spr_u201D_.put(123, 123);
      spr_u201D_.put(124, 124);
      spr_u201D_.put(125, 125);
      spr_u201D_.put(126, 126);
      spr_u201D_.put(127, 63);
      spr_u201D_.put(128, 171);
      spr_u201D_.put(129, 187);
      spr_u201D_.put(130, 8230);
      spr_u201D_.put(131, 3656);
      spr_u201D_.put(132, 3657);
      spr_u201D_.put(133, 3658);
      spr_u201D_.put(134, 3659);
      spr_u201D_.put(135, 3660);
      spr_u201D_.put(136, 3656);
      spr_u201D_.put(137, 3657);
      spr_u201D_.put(138, 3658);
      spr_u201D_.put(139, 3659);
      spr_u201D_.put(140, 3660);
      spr_u201D_.put(141, 8220);
      spr_u201D_.put(142, 8221);
      spr_u201D_.put(143, 3661);
      spr_u201D_.put(144, 63);
      spr_u201D_.put(145, 8226);
      spr_u201D_.put(146, 3633);
      spr_u201D_.put(147, 3655);
      spr_u201D_.put(148, 3636);
      spr_u201D_.put(149, 3637);
      spr_u201D_.put(150, 3638);
      spr_u201D_.put(151, 3639);
      spr_u201D_.put(152, 3656);
      spr_u201D_.put(153, 3657);
      spr_u201D_.put(154, 3658);
      spr_u201D_.put(155, 3659);
      spr_u201D_.put(156, 3660);
      spr_u201D_.put(157, 8216);
      spr_u201D_.put(158, 8217);
      spr_u201D_.put(159, 63);
      spr_u201D_.put(160, 160);
      spr_u201D_.put(161, 3585);
      spr_u201D_.put(162, 3586);
      spr_u201D_.put(163, 3587);
      spr_u201D_.put(164, 3588);
      spr_u201D_.put(165, 3589);
      spr_u201D_.put(166, 3590);
      spr_u201D_.put(167, 3591);
      spr_u201D_.put(168, 3592);
      spr_u201D_.put(169, 3593);
      spr_u201D_.put(170, 3594);
      spr_u201D_.put(171, 3595);
      spr_u201D_.put(172, 3596);
      spr_u201D_.put(173, 3597);
      spr_u201D_.put(174, 3598);
      spr_u201D_.put(175, 3599);
      spr_u201D_.put(176, 3600);
      spr_u201D_.put(177, 3601);
      spr_u201D_.put(178, 3602);
      spr_u201D_.put(179, 3603);
      spr_u201D_.put(180, 3604);
      spr_u201D_.put(181, 3605);
      spr_u201D_.put(182, 3606);
      spr_u201D_.put(183, 3607);
      spr_u201D_.put(184, 3608);
      spr_u201D_.put(185, 3609);
      spr_u201D_.put(186, 3610);
      spr_u201D_.put(187, 3611);
      spr_u201D_.put(188, 3612);
      spr_u201D_.put(189, 3613);
      spr_u201D_.put(190, 3614);
      spr_u201D_.put(191, 3615);
      spr_u201D_.put(192, 3616);
      spr_u201D_.put(193, 3617);
      spr_u201D_.put(194, 3618);
      spr_u201D_.put(195, 3619);
      spr_u201D_.put(196, 3620);
      spr_u201D_.put(197, 3621);
      spr_u201D_.put(198, 3622);
      spr_u201D_.put(199, 3623);
      spr_u201D_.put(200, 3624);
      spr_u201D_.put(201, 3625);
      spr_u201D_.put(202, 3626);
      spr_u201D_.put(203, 3627);
      spr_u201D_.put(204, 3628);
      spr_u201D_.put(205, 3629);
      spr_u201D_.put(206, 3630);
      spr_u201D_.put(207, 3631);
      spr_u201D_.put(208, 3632);
      spr_u201D_.put(209, 3633);
      spr_u201D_.put(210, 3634);
      spr_u201D_.put(211, 3635);
      spr_u201D_.put(212, 3636);
      spr_u201D_.put(213, 3637);
      spr_u201D_.put(214, 3638);
      spr_u201D_.put(215, 3639);
      spr_u201D_.put(216, 3640);
      spr_u201D_.put(217, 3641);
      spr_u201D_.put(218, 3642);
      spr_u201D_.put(219, 65279);
      spr_u201D_.put(220, 8203);
      spr_u201D_.put(221, 8211);
      spr_u201D_.put(222, 8212);
      spr_u201D_.put(223, 3647);
      spr_u201D_.put(224, 3648);
      spr_u201D_.put(225, 3649);
      spr_u201D_.put(226, 3650);
      spr_u201D_.put(227, 3651);
      spr_u201D_.put(228, 3652);
      spr_u201D_.put(229, 3653);
      spr_u201D_.put(230, 3654);
      spr_u201D_.put(231, 3655);
      spr_u201D_.put(232, 3656);
      spr_u201D_.put(233, 3657);
      spr_u201D_.put(234, 3658);
      spr_u201D_.put(235, 3659);
      spr_u201D_.put(236, 3660);
      spr_u201D_.put(237, 3661);
      spr_u201D_.put(238, 8482);
      spr_u201D_.put(239, 3663);
      spr_u201D_.put(240, 3664);
      spr_u201D_.put(241, 3665);
      spr_u201D_.put(242, 3666);
      spr_u201D_.put(243, 3667);
      spr_u201D_.put(244, 3668);
      spr_u201D_.put(245, 3669);
      spr_u201D_.put(246, 3670);
      spr_u201D_.put(247, 3671);
      spr_u201D_.put(248, 3672);
      spr_u201D_.put(249, 3673);
      spr_u201D_.put(250, 174);
      spr_u201D_.put(251, 169);
      spr_u201D_.put(252, 63);
      spr_u201D_.put(253, 63);
      spr_u201D_.put(254, 63);
      spr_u201D_.put(255, 63);
      Iterator iterator = spr_u201D_.entrySet().iterator();

      while (iterator.hasNext()) {
         Entry entry;
         if ((Integer)(entry = (Entry)iterator.next()).getKey() != 127
            && ((Integer)entry.getKey() < 131 || (Integer)entry.getKey() > 159)
            && (Integer)entry.getKey() < 252) {
            spr_u2031_.put((Integer)entry.getValue(), (Integer)entry.getKey());
         }
      }
   }

   @Override
   public char spr_u252E__u215B_/* $VF was: spr┮⅛ */(byte i) {
      return (char)spr_u201D_.get(i & 0xFF).intValue();
   }
}
