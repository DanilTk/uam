package com.uap.shared.exception;

import lombok.Getter;
import lombok.NonNull;
import org.springframework.lang.Nullable;

import java.util.UUID;

@Getter
public class ObjectNotFoundException extends BaseException {

	@NonNull
	private final String friendlyMessage;

	private ObjectNotFoundException(@NonNull String friendlyMessage) {
		super(friendlyMessage);
		this.friendlyMessage = friendlyMessage;
	}

	public ObjectNotFoundException() {
		this("Object not found");
	}

	public static ObjectNotFoundException byUid(@Nullable UUID uuid) {
		return create(String.valueOf(uuid), ObjectFieldName.UID, null);
	}

	public static ObjectNotFoundException byUid(@Nullable String uid, @NonNull Class<?> objectClass) {
		return create(String.valueOf(uid), ObjectFieldName.UID, objectClass.getSimpleName());
	}

	public static ObjectNotFoundException byUuid(@Nullable UUID uid, @NonNull Class<?> objectClass) {
		return create(String.valueOf(uid), ObjectFieldName.UUID, objectClass.getSimpleName());
	}

	public static ObjectNotFoundException byFieldName(@Nullable String fieldValue,
													  @NonNull ObjectFieldName fieldName,
													  @NonNull Class<?> objectClass) {
		return create(fieldValue, fieldName, objectClass.getSimpleName());
	}

	private static ObjectNotFoundException create(@Nullable String fieldValue, @NonNull ObjectFieldName fieldName,
												  @Nullable String objectType) {
		ObjectNotFoundException exception = new ObjectNotFoundException(String.format("%s searched by %s" +
			" : %s not found", objectType != null ? objectType : "Object", fieldName, fieldValue));
		return exception;
	}

}
