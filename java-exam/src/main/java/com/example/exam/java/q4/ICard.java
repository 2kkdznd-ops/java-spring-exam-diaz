package com.example.exam.java.q4;

/**
 * カードインタフェース。
 */
public interface ICard {

    /**
     * カードの絵柄を取得する。
     *
     * @return 絵柄.
     */
    Suit getSuit();

    /**
     * カードのランクを取得する。
     *
     * @return ランク.
     */
    Rank getRank();

}
