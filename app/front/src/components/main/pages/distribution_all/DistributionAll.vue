<script setup lang="ts">
import { AccessTokenNotFoundError, getErrorMessage, getErrorUniqueIdMessage, getLoginUser, MessageConstants, MessageView, PagingControl, TokenRefreshError, type LeastUserDtoInterface } from 'seijishikin-jp-normalize_common-tool';
import { computed, ref, toRaw, type ComputedRef, type Ref } from 'vue';
import RoutePathConstants from '../../../../routePathConstants';
import AdminInfo from '../../common/user_info/AdminInfo.vue';
import { DistributionAllCapsuleDto, type DistributionAllCapsuleDtoInterface } from '../../dto/distribution_all/distributionAllCapsuleDto.ts';

// よく使う定数
const BLANK: string = "";
const INIT_NUMBER: number = 0;
const INIT_BOOLEAN: boolean = false;
// const SERVER_STATUS_OK: number = 200;
const SERVER_STATUS_ERROR: number = 400;
const SEARCH_LIMIT: number = 20;
const INQUIRE_FLG: boolean = false;
const ERR_MESS_ONLY: boolean = true;
const MESS_PAGE_NAME: string = "ユーザ全配信(メンテ予定など)";
const INIT_CALLER: string = "no branch";

// メッセージボックス表示定数
const infoLevel: Ref<number> = ref(MessageConstants.LEVEL_NONE);
const messageType: Ref<number> = ref(MessageConstants.VIEW_NONE);
const caller: Ref<string> = ref(INIT_CALLER);
const message: Ref<string> = ref(BLANK);

// ユーザ呼び出し
const userDto: Ref<LeastUserDtoInterface> = ref(getLoginUser());

// Paging
// const pageNumber: Ref<number> = ref(INIT_NUMBER);
// const allCount: Ref<number> = ref(INIT_NUMBER);
// const limit: Ref<number> = ref(SEARCH_LIMIT);

// back側アクセス
const urlBack: string = RoutePathConstants.DOMAIN + RoutePathConstants.BASE_PATH;

const capsuleDto: Ref<DistributionAllCapsuleDtoInterface> = ref(new DistributionAllCapsuleDto());

const disableSave: ComputedRef<boolean> = computed(() => BLANK !== capsuleDto.value.mailAddTrial);

function recieveSubmit() {
    infoLevel.value = 0;
    messageType.value = 0;
}

function onCancel() {
    history.back();
}

function onSave() {
    capsuleDto.value.userDto = userDto.value;
    alert(JSON.stringify(capsuleDto.value));
    alert("全配信");
}

</script>
<template>
    <!-- SE権限 -->
    <AdminInfo :user-dto="userDto"></AdminInfo>

    <h1>{{ MESS_PAGE_NAME }}</h1>


    <div class="one-line">
        <div class="left-area">
            メッセージタイトル
        </div>
        <div class="right-area">
            <input type="text" v-model="capsuleDto.messageTitle" class="name-input">
        </div>
    </div>

    <div class="one-line">
        <div class="left-area">
            メッセージ内容
        </div>
        <div class="right-area">
            <textarea v-model="capsuleDto.messageBody" class="max-input"></textarea>
        </div>
    </div>


    <div class="one-line">
        <div class="left-area">
            テスト配信(メールアドレス)
        </div>
        <div class="right-area">
            <input type="text" v-model="capsuleDto.mailAddTrial"> <button class="left-space"
                :disabled="!disableSave">送信</button>
        </div>
    </div>
    <div class="footer">
        <button class="footer-button" @click="onCancel">キャンセル</button>
        <button class="footer-button left-space" @click="onSave" :disabled="disableSave">全員に配信</button>
    </div>

    <!-- メッセージ表示    -->
    <div class="overMessage" v-if="messageType !== MessageConstants.VIEW_NONE">
        <MessageView :info-level="infoLevel" :message-type="messageType" :title="MESS_PAGE_NAME" :message="message"
            :caller="caller" @send-submit="recieveSubmit">
        </MessageView>
    </div>

</template>
<style scoped></style>
