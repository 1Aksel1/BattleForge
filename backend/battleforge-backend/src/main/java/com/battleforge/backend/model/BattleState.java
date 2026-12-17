package com.battleforge.backend.model;

import com.battleforge.backend.shared.enums.BattleStatus;
import com.battleforge.backend.shared.enums.BattleWinner;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "battle_state", indexes = {
        @Index(name = "idx_battle_state_status", columnList = "status")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BattleState {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "hero_battle_state_id")
    private HeroBattleState hero;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "monster_battle_state_id")
    private MonsterBattleState monster;

    @Enumerated(EnumType.STRING)
    private BattleStatus status;

    @Enumerated(EnumType.STRING)
    private BattleWinner winner;

    @ManyToOne
    @JoinColumn(name = "run_id")
    private Run run;

    @Builder.Default
    private Integer turnCount = 0;

}
