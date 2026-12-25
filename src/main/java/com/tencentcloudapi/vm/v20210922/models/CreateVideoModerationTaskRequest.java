/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.vm.v20210922.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateVideoModerationTaskRequest extends AbstractModel {

    /**
    * <p>该字段表示特定审核策略的编号，用于接口调度。需要提前在<a href="https://console.cloud.tencent.com/cms/clouds/manage">内容安全控制台</a>中创建策略后获取该Biztype字段，传入该字段，会根据业务场景在审核时调用相应的审核策略。 备注：Biztype仅为数字、字母与下划线的组合，长度为3-32个字符；不同Biztype关联不同的业务场景与识别能力策略，调用前请确认正确的Biztype。</p>
    */
    @SerializedName("BizType")
    @Expose
    private String BizType;

    /**
    * <p>任务类型：可选VIDEO（点播视频），LIVE_VIDEO（直播视频），VIDEO_AIGC（AI生成检测）</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>输入的任务信息，最多可以同时创建10个任务</p>
    */
    @SerializedName("Tasks")
    @Expose
    private TaskInput [] Tasks;

    /**
    * <p>可选参数，该字段表示回调签名的key信息，用于保证数据的安全性。 签名方法为在返回的HTTP头部添加 X-Signature 的字段，值为： seed + body 的 SHA256 编码和Hex字符串，在收到回调数据后，可以根据返回的body，用 <strong>sha256(seed + body)</strong>, 计算出 <code>X-Signature</code> 进行验证。<br>具体使用实例可参考 <a href="https://cloud.tencent.com/document/product/1265/104001#42dd87d2-580f-46cf-a953-639a787d1eda">回调签名示例</a>。</p>
    */
    @SerializedName("Seed")
    @Expose
    private String Seed;

    /**
    * <p>接收审核信息回调地址。如果设置了该字段，在审核过程中发现违规音频片段和画面截帧结果将发送至该接口。更多详情请参阅<a href="https://cloud.tencent.com/document/product/1265/104001">回调配置说明</a>。</p>
    */
    @SerializedName("CallbackUrl")
    @Expose
    private String CallbackUrl;

    /**
    * <p>审核排队优先级。当您有多个视频审核任务排队时，可以根据这个参数控制排队优先级。用于处理插队等逻辑。默认该参数为0</p>
    */
    @SerializedName("Priority")
    @Expose
    private Long Priority;

    /**
    * <p>该字段表示待检测对象对应的用户相关信息，若填入则可甄别相应违规风险用户</p>
    */
    @SerializedName("User")
    @Expose
    private User User;

    /**
    * <p>业务自定义Tag</p>
    */
    @SerializedName("BizTag")
    @Expose
    private String BizTag;

    /**
     * Get <p>该字段表示特定审核策略的编号，用于接口调度。需要提前在<a href="https://console.cloud.tencent.com/cms/clouds/manage">内容安全控制台</a>中创建策略后获取该Biztype字段，传入该字段，会根据业务场景在审核时调用相应的审核策略。 备注：Biztype仅为数字、字母与下划线的组合，长度为3-32个字符；不同Biztype关联不同的业务场景与识别能力策略，调用前请确认正确的Biztype。</p> 
     * @return BizType <p>该字段表示特定审核策略的编号，用于接口调度。需要提前在<a href="https://console.cloud.tencent.com/cms/clouds/manage">内容安全控制台</a>中创建策略后获取该Biztype字段，传入该字段，会根据业务场景在审核时调用相应的审核策略。 备注：Biztype仅为数字、字母与下划线的组合，长度为3-32个字符；不同Biztype关联不同的业务场景与识别能力策略，调用前请确认正确的Biztype。</p>
     */
    public String getBizType() {
        return this.BizType;
    }

    /**
     * Set <p>该字段表示特定审核策略的编号，用于接口调度。需要提前在<a href="https://console.cloud.tencent.com/cms/clouds/manage">内容安全控制台</a>中创建策略后获取该Biztype字段，传入该字段，会根据业务场景在审核时调用相应的审核策略。 备注：Biztype仅为数字、字母与下划线的组合，长度为3-32个字符；不同Biztype关联不同的业务场景与识别能力策略，调用前请确认正确的Biztype。</p>
     * @param BizType <p>该字段表示特定审核策略的编号，用于接口调度。需要提前在<a href="https://console.cloud.tencent.com/cms/clouds/manage">内容安全控制台</a>中创建策略后获取该Biztype字段，传入该字段，会根据业务场景在审核时调用相应的审核策略。 备注：Biztype仅为数字、字母与下划线的组合，长度为3-32个字符；不同Biztype关联不同的业务场景与识别能力策略，调用前请确认正确的Biztype。</p>
     */
    public void setBizType(String BizType) {
        this.BizType = BizType;
    }

    /**
     * Get <p>任务类型：可选VIDEO（点播视频），LIVE_VIDEO（直播视频），VIDEO_AIGC（AI生成检测）</p> 
     * @return Type <p>任务类型：可选VIDEO（点播视频），LIVE_VIDEO（直播视频），VIDEO_AIGC（AI生成检测）</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>任务类型：可选VIDEO（点播视频），LIVE_VIDEO（直播视频），VIDEO_AIGC（AI生成检测）</p>
     * @param Type <p>任务类型：可选VIDEO（点播视频），LIVE_VIDEO（直播视频），VIDEO_AIGC（AI生成检测）</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>输入的任务信息，最多可以同时创建10个任务</p> 
     * @return Tasks <p>输入的任务信息，最多可以同时创建10个任务</p>
     */
    public TaskInput [] getTasks() {
        return this.Tasks;
    }

    /**
     * Set <p>输入的任务信息，最多可以同时创建10个任务</p>
     * @param Tasks <p>输入的任务信息，最多可以同时创建10个任务</p>
     */
    public void setTasks(TaskInput [] Tasks) {
        this.Tasks = Tasks;
    }

    /**
     * Get <p>可选参数，该字段表示回调签名的key信息，用于保证数据的安全性。 签名方法为在返回的HTTP头部添加 X-Signature 的字段，值为： seed + body 的 SHA256 编码和Hex字符串，在收到回调数据后，可以根据返回的body，用 <strong>sha256(seed + body)</strong>, 计算出 <code>X-Signature</code> 进行验证。<br>具体使用实例可参考 <a href="https://cloud.tencent.com/document/product/1265/104001#42dd87d2-580f-46cf-a953-639a787d1eda">回调签名示例</a>。</p> 
     * @return Seed <p>可选参数，该字段表示回调签名的key信息，用于保证数据的安全性。 签名方法为在返回的HTTP头部添加 X-Signature 的字段，值为： seed + body 的 SHA256 编码和Hex字符串，在收到回调数据后，可以根据返回的body，用 <strong>sha256(seed + body)</strong>, 计算出 <code>X-Signature</code> 进行验证。<br>具体使用实例可参考 <a href="https://cloud.tencent.com/document/product/1265/104001#42dd87d2-580f-46cf-a953-639a787d1eda">回调签名示例</a>。</p>
     */
    public String getSeed() {
        return this.Seed;
    }

    /**
     * Set <p>可选参数，该字段表示回调签名的key信息，用于保证数据的安全性。 签名方法为在返回的HTTP头部添加 X-Signature 的字段，值为： seed + body 的 SHA256 编码和Hex字符串，在收到回调数据后，可以根据返回的body，用 <strong>sha256(seed + body)</strong>, 计算出 <code>X-Signature</code> 进行验证。<br>具体使用实例可参考 <a href="https://cloud.tencent.com/document/product/1265/104001#42dd87d2-580f-46cf-a953-639a787d1eda">回调签名示例</a>。</p>
     * @param Seed <p>可选参数，该字段表示回调签名的key信息，用于保证数据的安全性。 签名方法为在返回的HTTP头部添加 X-Signature 的字段，值为： seed + body 的 SHA256 编码和Hex字符串，在收到回调数据后，可以根据返回的body，用 <strong>sha256(seed + body)</strong>, 计算出 <code>X-Signature</code> 进行验证。<br>具体使用实例可参考 <a href="https://cloud.tencent.com/document/product/1265/104001#42dd87d2-580f-46cf-a953-639a787d1eda">回调签名示例</a>。</p>
     */
    public void setSeed(String Seed) {
        this.Seed = Seed;
    }

    /**
     * Get <p>接收审核信息回调地址。如果设置了该字段，在审核过程中发现违规音频片段和画面截帧结果将发送至该接口。更多详情请参阅<a href="https://cloud.tencent.com/document/product/1265/104001">回调配置说明</a>。</p> 
     * @return CallbackUrl <p>接收审核信息回调地址。如果设置了该字段，在审核过程中发现违规音频片段和画面截帧结果将发送至该接口。更多详情请参阅<a href="https://cloud.tencent.com/document/product/1265/104001">回调配置说明</a>。</p>
     */
    public String getCallbackUrl() {
        return this.CallbackUrl;
    }

    /**
     * Set <p>接收审核信息回调地址。如果设置了该字段，在审核过程中发现违规音频片段和画面截帧结果将发送至该接口。更多详情请参阅<a href="https://cloud.tencent.com/document/product/1265/104001">回调配置说明</a>。</p>
     * @param CallbackUrl <p>接收审核信息回调地址。如果设置了该字段，在审核过程中发现违规音频片段和画面截帧结果将发送至该接口。更多详情请参阅<a href="https://cloud.tencent.com/document/product/1265/104001">回调配置说明</a>。</p>
     */
    public void setCallbackUrl(String CallbackUrl) {
        this.CallbackUrl = CallbackUrl;
    }

    /**
     * Get <p>审核排队优先级。当您有多个视频审核任务排队时，可以根据这个参数控制排队优先级。用于处理插队等逻辑。默认该参数为0</p> 
     * @return Priority <p>审核排队优先级。当您有多个视频审核任务排队时，可以根据这个参数控制排队优先级。用于处理插队等逻辑。默认该参数为0</p>
     */
    public Long getPriority() {
        return this.Priority;
    }

    /**
     * Set <p>审核排队优先级。当您有多个视频审核任务排队时，可以根据这个参数控制排队优先级。用于处理插队等逻辑。默认该参数为0</p>
     * @param Priority <p>审核排队优先级。当您有多个视频审核任务排队时，可以根据这个参数控制排队优先级。用于处理插队等逻辑。默认该参数为0</p>
     */
    public void setPriority(Long Priority) {
        this.Priority = Priority;
    }

    /**
     * Get <p>该字段表示待检测对象对应的用户相关信息，若填入则可甄别相应违规风险用户</p> 
     * @return User <p>该字段表示待检测对象对应的用户相关信息，若填入则可甄别相应违规风险用户</p>
     */
    public User getUser() {
        return this.User;
    }

    /**
     * Set <p>该字段表示待检测对象对应的用户相关信息，若填入则可甄别相应违规风险用户</p>
     * @param User <p>该字段表示待检测对象对应的用户相关信息，若填入则可甄别相应违规风险用户</p>
     */
    public void setUser(User User) {
        this.User = User;
    }

    /**
     * Get <p>业务自定义Tag</p> 
     * @return BizTag <p>业务自定义Tag</p>
     */
    public String getBizTag() {
        return this.BizTag;
    }

    /**
     * Set <p>业务自定义Tag</p>
     * @param BizTag <p>业务自定义Tag</p>
     */
    public void setBizTag(String BizTag) {
        this.BizTag = BizTag;
    }

    public CreateVideoModerationTaskRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateVideoModerationTaskRequest(CreateVideoModerationTaskRequest source) {
        if (source.BizType != null) {
            this.BizType = new String(source.BizType);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Tasks != null) {
            this.Tasks = new TaskInput[source.Tasks.length];
            for (int i = 0; i < source.Tasks.length; i++) {
                this.Tasks[i] = new TaskInput(source.Tasks[i]);
            }
        }
        if (source.Seed != null) {
            this.Seed = new String(source.Seed);
        }
        if (source.CallbackUrl != null) {
            this.CallbackUrl = new String(source.CallbackUrl);
        }
        if (source.Priority != null) {
            this.Priority = new Long(source.Priority);
        }
        if (source.User != null) {
            this.User = new User(source.User);
        }
        if (source.BizTag != null) {
            this.BizTag = new String(source.BizTag);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "BizType", this.BizType);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamArrayObj(map, prefix + "Tasks.", this.Tasks);
        this.setParamSimple(map, prefix + "Seed", this.Seed);
        this.setParamSimple(map, prefix + "CallbackUrl", this.CallbackUrl);
        this.setParamSimple(map, prefix + "Priority", this.Priority);
        this.setParamObj(map, prefix + "User.", this.User);
        this.setParamSimple(map, prefix + "BizTag", this.BizTag);

    }
}

