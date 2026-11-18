import { FrameworkCapsuleDto, LeastUserDto, type FrameworkCapsuleDtoInterface, type LeastUserDtoInterface } from "seijishikin-jp-normalize_common-tool";

interface EditUserPersonCapsuleDtoInterface extends FrameworkCapsuleDtoInterface {

    /** タスク開始通知有無 */
    isAlertTaskStart: boolean;

    /** タスク終了通知有無 */
    isAlertTaskEnd: boolean;

    /** ユーザ編集内容 */
    editUser: LeastUserDtoInterface;
}

class EditUserPersonCapsuleDto extends FrameworkCapsuleDto implements EditUserPersonCapsuleDtoInterface {

    /** タスク開始通知有無 */
    isAlertTaskStart: boolean;

    /** タスク終了通知有無 */
    isAlertTaskEnd: boolean;

    /** ユーザ編集内容 */
    editUser: LeastUserDtoInterface;

    constructor() {
        super();

        const INIT_BOOLEAN: boolean = false;

        this.isAlertTaskStart = INIT_BOOLEAN;
        this.isAlertTaskEnd = INIT_BOOLEAN;
        this.editUser = new LeastUserDto();
    }
}

export { type EditUserPersonCapsuleDtoInterface, EditUserPersonCapsuleDto }