/**
 * 定数インターフェース
 */
public interface ARConstant {

	// 画面のデフォルトの大きさ
	public static int		WIDTH					= 800;
	public static int		HEIGHT					= 800;

	/** フェーズ−初期化 */
	public static int		PHASE_INIT				= 0;

	/** フェーズ−タイトル１ */
	public static int		PHASE_TITLE_1			= 1;

	/** フェーズ−タイトル２ */
	public static int		PHASE_TITLE_2			= 2;

	/** フェーズ−タイトル３ */
	public static int		PHASE_TITLE_3			= 3;

	/** フェーズ−ステージスタート */
	public static int		PHASE_STAGE_START		= 4;

	/** フェーズ−ゲーム中 */
	public static int		PHASE_GAME				= 5;

	/** フェーズ−ステージクリア１ */
	public static int		PHASE_STAGE_CLEAR_1		= 6;

	/** フェーズ−ステージクリア２ */
	public static int		PHASE_STAGE_CLEAR_2		= 7;

	/** フェーズ−クラッシュ */
	public static int		PHASE_CLASH				= 8;

	/** フェーズ−ゲームオーバー */
	public static int		PHASE_GAMEOVER			= 9;

}
