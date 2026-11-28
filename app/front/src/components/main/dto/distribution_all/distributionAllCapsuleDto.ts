import { FrameworkCapsuleDto, type FrameworkCapsuleDtoInterface } from "seijishikin-jp-normalize_common-tool";

interface DistributionAllCapsuleDtoInterface extends FrameworkCapsuleDtoInterface {

    /** メッセージタイトル */
    messageTitle: string;

    /** メッセージ内容 */
    messageBody: string;

    /** テスト配信アドレス */
    mailAddTrial: string;
}

class DistributionAllCapsuleDto extends FrameworkCapsuleDto
    implements DistributionAllCapsuleDtoInterface {

    /** メッセージタイトル */
    messageTitle: string;

    /** メッセージ内容 */
    messageBody: string;

    /** テスト配信アドレス */
    mailAddTrial: string;

    constructor() {
        super();

        const INIT_STRING: string = "";

        this.messageTitle = INIT_STRING;
        this.messageBody = INIT_STRING;
        this.mailAddTrial = INIT_STRING;
    }
}

export { type DistributionAllCapsuleDtoInterface, DistributionAllCapsuleDto }
